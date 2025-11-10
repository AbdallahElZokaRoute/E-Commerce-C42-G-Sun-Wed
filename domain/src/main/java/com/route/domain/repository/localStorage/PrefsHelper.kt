package com.route.domain.repository.localStorage

interface PrefsHelper {
    suspend fun getToken(): String
    suspend fun setToken(token: String)
}