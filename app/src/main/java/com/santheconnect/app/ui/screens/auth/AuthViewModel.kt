package com.santheconnect.app.ui.screens.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.auth.FirebaseUser
import com.santheconnect.app.data.repository.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _authState = MutableStateFlow<AuthState>(AuthState.Idle)
    val authState: StateFlow<AuthState> = _authState.asStateFlow()

    init {
        checkAuthStatus()
    }

    private fun checkAuthStatus() {
        if (authRepository.isUserLoggedIn()) {
            _authState.value = AuthState.Authenticated(authRepository.currentUser!!)
        }
    }

    fun handleSignInResult(user: FirebaseUser?) {
        if (user != null) {
            _authState.value = AuthState.Loading
            viewModelScope.launch {
                try {
                    authRepository.saveUserToFirestore(user)
                    _authState.value = AuthState.Authenticated(user)
                } catch (e: Exception) {
                    _authState.value = AuthState.Error(e.message ?: "Failed to save user data")
                }
            }
        } else {
            _authState.value = AuthState.Error("Sign in failed")
        }
    }

    fun setError(message: String) {
        _authState.value = AuthState.Error(message)
    }
}

sealed class AuthState {
    object Idle : AuthState()
    object Loading : AuthState()
    data class Authenticated(val user: FirebaseUser) : AuthState()
    data class Error(val message: String) : AuthState()
}
