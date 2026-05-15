package com.santheconnect.app.ui.screens.addlocation

import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.santheconnect.app.data.model.Location
import com.santheconnect.app.data.remote.GeminiService
import com.santheconnect.app.data.remote.StorageService
import com.santheconnect.app.data.repository.AuthRepository
import com.santheconnect.app.data.repository.LocationRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AddLocationViewModel @Inject constructor(
    private val locationRepository: LocationRepository,
    private val storageService: StorageService,
    private val geminiService: GeminiService,
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<AddLocationUiState>(AddLocationUiState.Idle)
    val uiState: StateFlow<AddLocationUiState> = _uiState.asStateFlow()

    private val _suggestedTags = MutableStateFlow<List<String>>(emptyList())
    val suggestedTags: StateFlow<List<String>> = _suggestedTags.asStateFlow()

    fun generateTags(description: String) {
        if (description.isBlank()) return
        viewModelScope.launch {
            val tags = geminiService.generateTags(description)
            _suggestedTags.value = tags
        }
    }

    fun submitLocation(
        name: String,
        description: String,
        category: String,
        village: String,
        district: String,
        timing: String,
        santheDays: List<String>,
        tags: List<String>,
        imageUri: Uri?
    ) {
        _uiState.value = AddLocationUiState.Loading
        viewModelScope.launch {
            try {
                val imageUrl = if (imageUri != null) {
                    storageService.uploadImage(imageUri)
                } else {
                    ""
                }

                val location = Location(
                    name = name,
                    description = description,
                    category = category,
                    village = village,
                    district = district,
                    timing = timing,
                    santheDays = santheDays,
                    tags = tags,
                    imageUrls = if (imageUrl.isNotEmpty()) listOf(imageUrl) else emptyList(),
                    addedBy = authRepository.currentUser?.uid ?: "guest"
                )

                locationRepository.addLocation(location)
                _uiState.value = AddLocationUiState.Success
            } catch (e: Exception) {
                _uiState.value = AddLocationUiState.Error(e.message ?: "Failed to add location")
            }
        }
    }
}

sealed class AddLocationUiState {
    object Idle : AddLocationUiState()
    object Loading : AddLocationUiState()
    object Success : AddLocationUiState()
    data class Error(val message: String) : AddLocationUiState()
}
