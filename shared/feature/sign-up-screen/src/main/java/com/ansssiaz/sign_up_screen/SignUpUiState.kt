package com.ansssiaz.sign_up_screen

data class SignUpUiState(
    val uiState: SignUpEvent = SignUpEvent.Nothing,
    val name: String = "",
    val email: String = "",
    val password: String = "",
    val passwordVisible: Boolean = false
)

sealed class SignUpEvent {
    object Nothing : SignUpEvent()
    object Success : SignUpEvent()
    object Error : SignUpEvent()
    object Loading : SignUpEvent()
}