package com.route.data.repository.auth

import com.route.domain.base.Resource
import com.route.domain.entities.auth.AuthResponseEntity
import com.route.domain.entities.auth.request.LoginRequestEntity
import com.route.domain.entities.auth.request.RegisterRequestEntity
import com.route.domain.repository.auth.AuthRemoteDataSource
import com.route.domain.repository.auth.AuthRepository
import com.route.domain.repository.localStorage.PrefsHelper
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class AuthRepositoryImpl @Inject constructor(
    private val remoteDataSource: AuthRemoteDataSource,
    private val prefsHelper: PrefsHelper
) :
    AuthRepository {
    override fun login(request: LoginRequestEntity): Flow<Resource<AuthResponseEntity?>> {
        return remoteDataSource.login(request)
    }


    override fun register(request: RegisterRequestEntity): Flow<Resource<AuthResponseEntity?>> {
        return remoteDataSource.register(request)
    }
}
