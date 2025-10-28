package com.route.data.mappers.auth

import com.route.data.models.auth.AuthResponseModel
import com.route.data.models.auth.UserModel
import com.route.data.models.auth.request.LoginRequestModel
import com.route.data.models.auth.request.RegisterRequestModel
import com.route.domain.entities.auth.AuthResponseEntity
import com.route.domain.entities.auth.UserEntity
import com.route.domain.entities.auth.request.LoginRequestEntity
import com.route.domain.entities.auth.request.RegisterRequestEntity

fun LoginRequestEntity.toModel(): LoginRequestModel = LoginRequestModel(password, email)

fun RegisterRequestEntity.toModel(): RegisterRequestModel =
    RegisterRequestModel(password, phone, rePassword, name, email)

fun AuthResponseModel.toEntity(): AuthResponseEntity =
    AuthResponseEntity(message, user?.toEntity(), token)

fun UserModel.toEntity(): UserEntity = UserEntity(role, name, email)
