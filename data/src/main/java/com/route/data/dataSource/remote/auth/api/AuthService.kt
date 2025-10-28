package com.route.data.dataSource.remote.auth.api

import com.route.data.models.auth.AuthResponseModel
import com.route.data.models.auth.request.LoginRequestModel
import com.route.data.models.auth.request.RegisterRequestModel
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface AuthService {
    @POST("auth/signin")
    suspend fun login(@Body requestModel: LoginRequestModel): Response<AuthResponseModel?>

    @POST("auth/signup")
    suspend fun register(@Body requestModel: RegisterRequestModel): Response<AuthResponseModel?>

}
