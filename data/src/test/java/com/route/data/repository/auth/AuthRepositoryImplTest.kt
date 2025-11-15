package com.route.data.repository.auth

import app.cash.turbine.test
import com.route.domain.base.Resource
import com.route.domain.entities.auth.AuthResponseEntity
import com.route.domain.entities.auth.request.LoginRequestEntity
import com.route.domain.entities.auth.request.RegisterRequestEntity
import com.route.domain.repository.auth.AuthRemoteDataSource
import com.route.domain.repository.auth.AuthRepository
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertTrue
import org.junit.Test


class AuthRepositoryImplTest {
    val authRepository: AuthRepository = mockk()
    val remoteDataSource: AuthRemoteDataSource = mockk()

    @Test
    fun `login() function should call remote Data Source at least once `() {
        // Triple- A   Rule
        //  Arrange
        val loginRequestEntity = LoginRequestEntity(password = "123456", email = "ahmed@route.com")
        coEvery { authRepository.login(loginRequestEntity) } returns flowOf(Resource.Loading())
        authRepository.login(loginRequestEntity)
        coVerify(atLeast = 1) { authRepository.login(request = loginRequestEntity) }
        // Act
        coEvery { remoteDataSource.login(request = loginRequestEntity) } returns flowOf(Resource.Loading())
        remoteDataSource.login(loginRequestEntity)
        coVerify(atLeast = 1) { remoteDataSource.login(request = loginRequestEntity) }

        // Assert

    }

    @Test
    fun `register() function should call remote Data Source at least once `() {
        // Triple- A   Rule
        //  Arrange
        val registerRequestEntity =
            RegisterRequestEntity(
                password = "123456",
                email = "ahmed@route.com",
                phone = "012345568",
                rePassword = "123456",
                name = "Ahmed"
            ) // Logic
        coEvery { authRepository.register(registerRequestEntity) } returns flowOf(Resource.Loading())
        authRepository.register(registerRequestEntity)
        coVerify(atLeast = 1) { authRepository.register(request = registerRequestEntity) }
        // Act
        coEvery { remoteDataSource.register(request = registerRequestEntity) } returns flowOf(
            Resource.Loading()
        )
        remoteDataSource.register(registerRequestEntity)
        coVerify(atLeast = 1) { remoteDataSource.register(request = registerRequestEntity) }

        // Assert

    }

    @Test
    fun `login() with Correct credentials then returns Success `() = runBlocking {
        // Arrange
        val loginRequestEntity = LoginRequestEntity(password = "123456", email = "ahmed@route.com")
        coEvery { authRepository.login(loginRequestEntity) } returns flowOf(
            Resource.Success(
                AuthResponseEntity()
            )
        )
        // Act
        val response = authRepository.login(loginRequestEntity)
        // Assert
        response.test {
            assertTrue(awaitItem() is Resource.Success)
            awaitComplete()
        }
    }

    @Test
    fun `register() with Correct credentials then returns Success `() = runBlocking {
        // Arrange
        val registerRequestEntity =
            RegisterRequestEntity(
                password = "123456",
                email = "ahmed@route.com",
                phone = "012345568",
                rePassword = "123456",
                name = "Ahmed"
            ) // Logic
        coEvery { authRepository.register(registerRequestEntity) } returns flowOf(
            Resource.Success(
                AuthResponseEntity()
            )
        )
        // Act
        val response = authRepository.register(registerRequestEntity)
        // Assert
        response.test {
            assertTrue(awaitItem() is Resource.Success)
            awaitComplete()
        }
    }

}