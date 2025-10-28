package com.route.data.dataSource.remote.auth

import com.google.gson.Gson
import com.route.data.base.BaseRemoteDataSource
import com.route.data.dataSource.remote.auth.api.AuthService
import com.route.data.mappers.auth.toEntity
import com.route.data.mappers.auth.toModel
import com.route.data.models.ErrorModel
import com.route.domain.base.Resource
import com.route.domain.base.mapResource
import com.route.domain.entities.auth.AuthResponseEntity
import com.route.domain.entities.auth.request.LoginRequestEntity
import com.route.domain.entities.auth.request.RegisterRequestEntity
import com.route.domain.repository.auth.AuthRemoteDataSource
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class AuthRemoteDataSourceImpl @Inject constructor(
    private val service: AuthService
) : BaseRemoteDataSource(), AuthRemoteDataSource {

    override fun login(request: LoginRequestEntity): Flow<Resource<AuthResponseEntity?>> =
        safeAPICall {
            service.login(request.toModel())
        }.map { it.mapResource { it?.toEntity() } }

    override fun register(request: RegisterRequestEntity): Flow<Resource<AuthResponseEntity?>> =
        safeAPICall {
            service.register(request.toModel())
        }.map { it.mapResource { it?.toEntity() } }
}
