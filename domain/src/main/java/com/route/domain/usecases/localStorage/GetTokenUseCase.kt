package com.route.domain.usecases.localStorage

import com.route.domain.repository.localStorage.PrefsHelper
import javax.inject.Inject

class GetTokenUseCase @Inject constructor(
    private val prefsHelper: PrefsHelper
) {

    suspend fun invoke(): String {
        return prefsHelper.getToken()
    }
}