package com.route.data.base

import com.google.gson.Gson
import com.route.data.models.ErrorModel
import com.route.domain.base.Resource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import retrofit2.Response

open class BaseRemoteDataSource {

    fun <T> safeAPICall(call: suspend () -> Response<T?>): Flow<Resource<T?>> = flow {
        emit(Resource.Loading())
        try {
            val response = call()
            if (response.isSuccessful) {
                emit(Resource.Success(response.body()))
            } else {
                val error =
                    Gson().fromJson(response.errorBody()?.string(), ErrorModel::class.java)
                emit(Resource.Error(error.message ?: error.statusMsg ?: ""))
            }
        } catch (e: Exception) {
            emit(Resource.Error(e.message ?: "Something went wrong."))
        }
    }
}