package com.route.domain.usecases.auth

import com.route.domain.entities.auth.request.LoginRequestEntity
import com.route.domain.repository.auth.AuthRepository
import javax.inject.Inject

class LoginUseCase @Inject constructor(private val repository: AuthRepository) {
    fun invoke(request: LoginRequestEntity) = repository.login(request)
}