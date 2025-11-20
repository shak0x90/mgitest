package com.devshakil.mgi.network

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.Observer
import java.util.Date

data class DataResource<out T> constructor(
    val status: Status,
    val data: T? = null,
    val errorType: ErrorType? = null,
    val code: Int = 0,
    val message: String? = null,
    val date: Date? = null,
    val errors: Map<String, List<String>>? = null,
    val xmaxcap:List<String>? = null// Use a Map for different error types
) {
    companion object {
        fun <T> success(
            data: T?,
            code: Int = 0,
            date: Date? = null
        ): DataResource<T> {
            return DataResource(
                status = Status.SUCCESS,
                data = data,
                code = code,
                date = date
            )
        }

        fun <T> error(
            errorType: ErrorType?,
            code: Int?,
            message: String?,
            data: T? = null,
            date: Date? = null,
            errors: Map<String, List<String>>? = null,
            xmaxcap: List<String>? = null
        ): DataResource<T> {
            val extractedMessage = when {
                // Case: Data is a nested structure
                data is Map<*, *> -> {
                    val nestedData = data["data"] as? Map<*, *>
                    nestedData?.get("error") as? String ?: message
                }
                // Case: Errors in the map
                errors?.isNotEmpty() == true -> {
                    errors.values.flatten().joinToString(", ")
                }
                // Default to the message passed
                else -> message
            }

            return DataResource(
                status = Status.ERROR,
                errorType = errorType,
                code = code ?: 0,
                message = extractedMessage ?: "An unknown error occurred",
                data = data,
                date = date,
                errors = errors,
                xmaxcap = xmaxcap
            )
        }


        fun <T> loading(data: T?): DataResource<T> {
            return DataResource(
                status = Status.LOADING,
                data = data
            )
        }
    }
}

typealias DataBundle = DataResource<*>
typealias DataBundleLiveData = MutableLiveData<DataResource<*>>
typealias DataObserver = Observer<DataResource<*>>

enum class Status {
    SUCCESS, ERROR, LOADING
}

enum class ErrorType {
    NETWORK, IO, UNKNOWN, API
}