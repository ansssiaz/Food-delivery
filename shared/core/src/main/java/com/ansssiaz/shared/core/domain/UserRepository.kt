package com.ansssiaz.shared.core.domain

import com.ansssiaz.shared.core.data.models.SignUpResponse

interface UserRepository {
    suspend fun signUp(name: String, email: String, password: String): SignUpResponse
}