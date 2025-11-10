package com.route.domain.usecases.localStorage

import com.route.domain.repository.localStorage.PrefsHelper
import javax.inject.Inject

class SetTokenUseCase @Inject constructor(
    private val prefsHelper: PrefsHelper
) {
    suspend fun invoke(token: String) = prefsHelper.setToken(token)
}
