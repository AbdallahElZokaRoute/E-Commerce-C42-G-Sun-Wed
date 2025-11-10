package com.route.domain.usecases.auth

import com.route.domain.entities.auth.request.RegisterRequestEntity
import com.route.domain.repository.auth.AuthRepository
import javax.inject.Inject

class RegisterUseCase @Inject constructor(private val repository: AuthRepository) {
    fun invoke(request: RegisterRequestEntity) = repository.register(request)
}