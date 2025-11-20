package com.devshakil.mgi.network

import android.util.Log
import com.google.gson.Gson
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.withContext
import okhttp3.ResponseBody
import okio.IOException
import retrofit2.HttpException
import retrofit2.Response

suspend fun <T> safeApiCall(
    dispatcher: CoroutineDispatcher,
    apiCall: suspend () -> T
): DataResource<*> {
    return withContext(NonCancellable) {
        try {
            Log.e("Network", "enter here 1")
            val response = apiCall.invoke()
            response as Response<*>
            Log.e("Network", "$response enter here 1")
            if (response.isSuccessful) {
                DataResource.success(
                    data = response.body(),
                    code = response.code()
                )
            } else {
                response.errorBody().errorMessage?.let {
                    DataResource.error(
                        errorType = ErrorType.API,
                        code = response.code(),
                        message = it.data?.error,
                        data = it,


                        )
                } ?: kotlin.run {
                    DataResource.error(
                        errorType = ErrorType.UNKNOWN,
                        code = response.code(),
                        message = null

                    )
                }
            }
        } catch (throwable: Throwable) {
            Log.e("Network", "enter here 2")
            Log.e("Network", "${throwable} Network exceptions ")

            when (throwable) {
                is IOException -> {
                    DataResource.error(
                        errorType = ErrorType.IO,
                        code = null,
                        message = throwable.localizedMessage
                    )
                }
                is HttpException -> {
                    DataResource.error(
                        errorType = ErrorType.NETWORK,
                        code = throwable.code(),
                        message = throwable.localizedMessage
                    )
                }
                else -> {
                    DataResource.error(
                        errorType = ErrorType.UNKNOWN,
                        code = null,
                        message = null
                    )
                }
            }
        }
    }
}


val ResponseBody?.errorMessage: ErrorResponse?
    get() {
        try {
            return Gson().fromJson<Any>(
                this!!.string(),
                ErrorResponse::class.java
            ) as? ErrorResponse
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return null
    }
