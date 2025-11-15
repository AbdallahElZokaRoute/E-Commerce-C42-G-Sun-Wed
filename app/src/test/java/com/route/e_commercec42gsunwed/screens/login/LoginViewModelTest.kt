package com.route.e_commercec42gsunwed.screens.login

import app.cash.turbine.test
import com.route.domain.base.Resource
import com.route.domain.entities.auth.AuthResponseEntity
import com.route.domain.entities.auth.request.LoginRequestEntity
import com.route.domain.usecases.auth.LoginUseCase
import com.route.domain.usecases.localStorage.SetTokenUseCase
import io.mockk.coEvery
import io.mockk.coJustAwait
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.test.TestCoroutineScheduler
import org.junit.Assert.assertTrue
import org.junit.Test
import kotlin.math.log


class LoginViewModelTest {
    val loginUseCase: LoginUseCase = mockk()
    val setTokenUseCase: SetTokenUseCase = mockk()
    val viewModel: LoginViewModel = LoginViewModel(loginUseCase, setTokenUseCase)
    val coroutineDispatcher = TestCoroutineScheduler

    @Test
    fun `login() with invalid data to verify that login Use Case is never called `() {
        // arrange
        val loginRequestEntity = LoginRequestEntity(password = "", email = "")
        // Act
        viewModel.login()

        // assert
        coVerify(exactly = 0) { loginUseCase.invoke(loginRequestEntity) }
    }

    @Test
    fun `login() with valid Data to verify that login Use Case is Called`() = runBlocking {
        viewModel.emailState.value = "ahmed@route.com"
        viewModel.passwordState.value = "123456"
        viewModel.login()
        coVerify(exactly = 1) {
            loginUseCase.invoke(
                LoginRequestEntity(
                    "123456",
                    "ahmed@route.com"
                )
            )
        }
    }

    @Test
    fun `login() with valid data the viewModel state should be initialized loading`() =
        runBlocking {
            viewModel.emailState.value = "ahmed@route.com"
            viewModel.passwordState.value = "123456"
            val request = LoginRequestEntity("123456", "ahmed@route.com")
            coEvery { loginUseCase.invoke(request) } returns flow {
                emit(Resource.Loading())
                delay(8_000)
                emit(Resource.Success(null))
            }
            viewModel.login()
            val response = loginUseCase.invoke(request)
            response.test {
                assertTrue(viewModel.states.value is LoginContract.States.Loading)
                cancelAndIgnoreRemainingEvents()
            }
        }

    @Test
    fun `login() with valid data the viewModel state should be initialized loading then Success`() =
        runBlocking {
            viewModel.emailState.value = "ahmed@route.com"
            viewModel.passwordState.value = "123456"
            val request = LoginRequestEntity("123456", "ahmed@route.com")
            coEvery { loginUseCase.invoke(request) } returns flow {
                emit(Resource.Loading())
                delay(1_000)
                emit(Resource.Success(null))
            }
            viewModel.login()
            val response = loginUseCase.invoke(request)
            response.test {
                assertTrue(awaitItem() is Resource.Loading)
                assertTrue(awaitItem() is Resource.Success)
                awaitComplete()
            }
        }

    @Test
    fun `login() with valid data And Success State Should call setToken Use Case exactly once`() =
        runBlocking {
            viewModel.emailState.value = "ahmed@route.com"
            viewModel.passwordState.value = "123456"
            val request = LoginRequestEntity("123456", "ahmed@route.com")
            coEvery { loginUseCase.invoke(request) } returns flow {
                emit(Resource.Loading())
                delay(1_000)
                emit(Resource.Success(AuthResponseEntity(token = "654321")))
            }
            viewModel.login()
            val response = loginUseCase.invoke(request)
            response.test {
                assertTrue(awaitItem() is Resource.Loading)
                val value = awaitItem()
                if (value is Resource.Success) {
                    assertTrue(value is Resource.Success)
                    coVerify(exactly = 1) { setTokenUseCase.invoke(value.data?.token ?: "") }
                }
                awaitComplete()
            }
        }
    //   Unit Testing ->   Verification
    //   Tuesday (8:00 PM ) ->  Payment Integration ->  Paymob  + Adaptive UI
    //   Saturday  (8:00 PM) ->   Q & A and Feedbacks & Group Photo
}
