package com.ansssiaz.shared.core.data.models

import kotlinx.serialization.Serializable

@Serializable
data class SignUpResponse(
    val token: String
)