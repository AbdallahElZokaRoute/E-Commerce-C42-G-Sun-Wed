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
    AuthResponseEntity(message, remoteUser?.toEntity(), token)

fun UserModel.toEntity(): UserEntity = UserEntity(role, name, email)
//            6:30PM   7:00PM
//            Unit Testing Part 2


//           6:30PM   7:00PM
//        Paymob & Adaptive UI   Tuesday 8:00 PM


//        Q & A  and Feedbacks and Group picture Friday 21 / 11 / 2025

//        Q & A
//

//           Presentation ->   States -> Kotlin Flows ()

//            Data Layer ->    DataResource<Success>  or   DataResource<Error>
//            Domain Layer ->  Resource <Success>     or   Resource<Error>
//            Presentation ->  MVI or MutableState<UIState>   Loading or Success or Error or Initial


// Unit Testing

