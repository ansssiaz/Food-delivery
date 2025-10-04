package com.ansssiaz.shared.core.data

import com.ansssiaz.shared.core.data.models.SignUpRequest
import com.ansssiaz.shared.core.domain.UserRepository
import javax.inject.Inject

class UserRepositoryImpl @Inject constructor(private val api: FoodApi) : UserRepository {
    override suspend fun signUp(name: String, email: String, password: String) =
        api.signUp(SignUpRequest(name = name, email = email, password = password))
}