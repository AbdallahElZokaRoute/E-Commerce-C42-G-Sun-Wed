package com.route.data.models.auth

data class AuthResponseModel(
	val message: String? = null,
	val user: UserModel? = null,
	val token: String? = null
)

data class UserModel(
	val role: String? = null,
	val name: String? = null,
	val email: String? = null
)

