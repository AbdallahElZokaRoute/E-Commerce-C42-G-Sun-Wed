package com.route.domain.repository.auth

import com.route.domain.base.Resource
import com.route.domain.entities.auth.AuthResponseEntity
import com.route.domain.entities.auth.request.LoginRequestEntity
import com.route.domain.entities.auth.request.RegisterRequestEntity
import kotlinx.coroutines.flow.Flow

interface AuthRepository {
    fun login(request: LoginRequestEntity): Flow<Resource<AuthResponseEntity?>>
     fun register(request: RegisterRequestEntity): Flow<Resource<AuthResponseEntity?>>
}

interface AuthRemoteDataSource {
    fun login(request: LoginRequestEntity): Flow<Resource<AuthResponseEntity?>>
     fun register(request: RegisterRequestEntity): Flow<Resource<AuthResponseEntity?>>
}

