package com.devshakil.mgi.network

import com.devshakil.mgi.ui.auth.model.LoginDT
import com.google.android.gms.common.internal.safeparcel.SafeParcelable.Param
import okhttp3.MultipartBody
import retrofit2.Response
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.GET
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.Part
import retrofit2.http.Query


interface ApiInterfacenew {



    @FormUrlEncoded
    @POST("api/auth/login")
    suspend fun login(
        @Field("username") employeeCode: String,
        @Field("password") password: String
    ): Response<LoginDT>



}