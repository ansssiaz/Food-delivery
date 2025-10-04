package com.ansssiaz.shared.core.data

import com.ansssiaz.shared.core.data.models.SignUpRequest
import com.ansssiaz.shared.core.data.models.SignUpResponse
import retrofit2.http.Body
import retrofit2.http.POST

interface FoodApi {
    @POST("auth/signup")
    suspend fun signUp(@Body request: SignUpRequest): SignUpResponse
}