package com.ansssiaz.sign_up_screen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ansssiaz.shared.core.domain.UserRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel
class SignUpViewModel @Inject constructor(val repository: UserRepository) : ViewModel() {
    private val _state = MutableStateFlow(SignUpUiState())
    val state = _state.asStateFlow()

    private val _navigationEvent = MutableSharedFlow<SignUpNavigationEvent>()
    val navigationEvent = _navigationEvent.asSharedFlow()

    fun onNameChange(name: String) {
        _state.update {
            it.copy(name = name)
        }
    }

    fun onEmailChange(email: String) {
        _state.update {
            it.copy(email = email)
        }
    }

    fun onPasswordChange(password: String) {
        _state.update {
            it.copy(password = password)
        }
    }

    fun onPasswordVisibleChange(passwordVisible: Boolean) {
        _state.update {
            it.copy(passwordVisible = passwordVisible)
        }
    }

    fun onSignUpButtonClick() {
        viewModelScope.launch {
            _state.update {
                it.copy(uiState = SignUpEvent.Loading)
            }
            try {
                val response = repository.signUp(
                    name = state.value.name,
                    email = state.value.email,
                    password = state.value.password
                )

                if (response.token.isNotEmpty()) {
                    _state.update {
                        it.copy(uiState = SignUpEvent.Success)
                    }
                    _navigationEvent.emit(SignUpNavigationEvent.NavigateToHome)
                }
            } catch (_: Exception) {
                _state.update {
                    it.copy(uiState = SignUpEvent.Error)
                }
            }
        }
    }

    fun onLogInClick() {
        viewModelScope.launch {
            _navigationEvent.emit(SignUpNavigationEvent.NavigateToLogIn)
        }
    }

    sealed class SignUpNavigationEvent {
        object NavigateToLogIn : SignUpNavigationEvent()
        object NavigateToHome : SignUpNavigationEvent()
    }
}