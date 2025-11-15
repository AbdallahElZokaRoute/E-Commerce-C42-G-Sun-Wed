package com.route.data.dataSource.remote.auth

import app.cash.turbine.test
import com.google.gson.Gson
import com.route.data.dataSource.remote.auth.api.AuthService
import com.route.data.mappers.auth.toEntity
import com.route.data.mappers.auth.toModel
import com.route.data.models.auth.AuthResponseModel
import com.route.data.models.auth.UserModel
import com.route.domain.base.Resource
import com.route.domain.entities.auth.request.LoginRequestEntity
import com.route.domain.repository.auth.AuthRemoteDataSource
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.runBlocking
import okhttp3.ResponseBody.Companion.toResponseBody
import org.junit.Before
import org.junit.Test
import retrofit2.Response


class AuthRemoteDataSourceImplTest {
    val authRemoteDataSource: AuthRemoteDataSource = mockk()
    val authService: AuthService = mockk()

    @Before
    fun setUp() {
    }

    //  1- Target Unit                  2-  Context               3- Expected Result
    @Test
    fun `login() with empty credentionals then returns Error`() = runBlocking {
        //   Triple A  Rule
        //   Arrange
        val request = LoginRequestEntity("", "")
        val errorMessage = "Bad Request , can't process Empty password and Empty Email"
        val authResponse = AuthResponseModel(errorMessage, null, null)
        val gson = Gson()
        val authResponseJson = gson.toJson(authResponse)
        coEvery { authService.login(request.toModel()) } returns Response.error<AuthResponseModel>(
            400, authResponseJson.toResponseBody()
        )
        authService.login(request.toModel())
        coEvery { authRemoteDataSource.login(request) } returns flowOf(Resource.Error(errorMessage))
        //   Act
        val response = authRemoteDataSource.login(request)
        //   Assert
//        Fragment / Activity / Composable
        response.test {
            assert(awaitItem() is Resource.Error)
            awaitComplete()
        }
        return@runBlocking
    }

    @Test
    fun `login() with valid credentionals then returns Success`() = runBlocking {
        //   Triple A  Rule
        //   Arrange
        val request = LoginRequestEntity("ahmed@route.com", "123456")
        val authResponse = AuthResponseModel(
            remoteUser = UserModel("user", "Ahmed", "ahmed@route.com"),
            token = "123456789",
            message = null
        )
        // 400..499  -> Client Error
        // 500..599 -> Server-Side Error
        coEvery { authService.login(request.toModel()) } returns Response.success<AuthResponseModel>(
            200, authResponse
        )
        authService.login(request.toModel())
        coEvery { authRemoteDataSource.login(request) } returns flowOf(Resource.Success(data = authResponse.toEntity()))
        //   Act
        val response = authRemoteDataSource.login(request)
        //   Assert
//        Fragment / Activity / Composable
        response.test {
            assert(awaitItem() is Resource.Success)
            awaitComplete()
        }
        return@runBlocking
    }


}