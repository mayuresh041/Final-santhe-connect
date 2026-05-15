package com.santheconnect.app.ui.screens.profile

import androidx.lifecycle.ViewModel
import com.santheconnect.app.data.repository.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val authRepository: AuthRepository
) : ViewModel() {

    fun getUserEmail(): String {
        return authRepository.currentUser?.email ?: "Guest User"
    }

    fun getUserName(): String {
        return authRepository.currentUser?.displayName ?: "Guest"
    }

    fun signOut() {
        authRepository.signOut()
    }
}
