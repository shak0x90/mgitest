package com.devshakil.mgi.di


import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.util.Log
import com.android.volley.BuildConfig
import com.devshakil.mgi.MainActivity
import com.devshakil.mgi.MyApp
import com.devshakil.mgi.network.ApiInterface
import com.devshakil.mgi.network.ApiInterfacenew
import com.devshakil.mgi.utils.BASE_URL


import com.google.gson.GsonBuilder

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import okhttp3.ConnectionPool
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import okhttp3.Protocol
import okhttp3.logging.HttpLoggingInterceptor

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {
    private const val TIME_OUT = 40L
    private const val CONNECTION_TIME_OUT = 30L



    @Provides
    fun provideOkHttpClient(
        @ApplicationContext context: Context,

    ): OkHttpClient {
        return OkHttpClient.Builder()
            .connectionPool(ConnectionPool(0, 1, TimeUnit.NANOSECONDS))
            .protocols(listOf(Protocol.HTTP_1_1))
            .connectTimeout(CONNECTION_TIME_OUT, TimeUnit.MINUTES)
            .readTimeout(TIME_OUT, TimeUnit.MINUTES)
            .retryOnConnectionFailure(false)
            .writeTimeout(TIME_OUT, TimeUnit.MINUTES)
            .addInterceptor(getLogInterceptors())
            .addNetworkInterceptor(RESPONSE_INTERCEPTOR)
            .addNetworkInterceptor(Interceptor { chain ->
                val request = chain.request().newBuilder().addHeader("Connection", "close").build()
                chain.proceed(request)
            })
            .followRedirects(false)
            .followSslRedirects(false)
            .build()
    }

    private fun getLogInterceptors(): Interceptor {
        return HttpLoggingInterceptor().apply {
            level = if (BuildConfig.DEBUG) HttpLoggingInterceptor.Level.BODY
            else HttpLoggingInterceptor.Level.BODY
        }
    }

    @Provides
    @Singleton
    fun provideRetrofit(okHttpClient: OkHttpClient): Retrofit {
        return Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(
                GsonConverterFactory.create(
                    GsonBuilder().serializeNulls().create()
                )
            )
            .client(okHttpClient)
            .build()
    }

    @Provides
    fun provideAuthApiService(retrofit: Retrofit): ApiInterface {
        return retrofit.create(ApiInterface::class.java)
    }

    @Provides
    fun provideAuthApiServiceNew(retrofit: Retrofit): ApiInterfacenew {
        return retrofit.create(ApiInterfacenew::class.java)
    }
}


private val RESPONSE_INTERCEPTOR = Interceptor { chain ->
    val originalResponse = chain.proceed(chain.request())
    if (originalResponse.code == Http_401 && isAlready_authorized_error) {
        isAlready_authorized_error = false
        Log.e("AUTHORIZATION_FAILED", "RESPONSE_INTERCEPTOR NetworkModule")
        val bundle = Bundle()
        bundle.putBoolean("AUTHORIZATION_FAILED", true)
        Intent(MyApp.instance, MainActivity::class.java)
        Intent.FLAG_ACTIVITY_CLEAR_TASK or Intent.FLAG_ACTIVITY_NEW_TASK


    }
    originalResponse
}

internal const val Http_401 = 401
internal var isAlready_authorized_error = true