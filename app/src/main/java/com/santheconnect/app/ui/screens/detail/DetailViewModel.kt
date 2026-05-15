package com.santheconnect.app.ui.screens.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.santheconnect.app.data.model.Location
import com.santheconnect.app.data.model.Review
import com.santheconnect.app.data.repository.LocationRepository
import com.santheconnect.app.data.repository.ReviewRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DetailViewModel @Inject constructor(
    private val locationRepository: LocationRepository,
    private val reviewRepository: ReviewRepository
) : ViewModel() {

    private val _location = MutableStateFlow<Location?>(null)
    val location: StateFlow<Location?> = _location.asStateFlow()

    private val _reviews = MutableStateFlow<List<Review>>(emptyList())
    val reviews: StateFlow<List<Review>> = _reviews.asStateFlow()

    fun loadLocation(id: String) {
        viewModelScope.launch {
            locationRepository.getLocationById(id).collectLatest {
                _location.value = it
            }
        }
        viewModelScope.launch {
            _reviews.value = reviewRepository.getReviewsForLocation(id)
        }
    }

    fun addReview(locationId: String, text: String, rating: Float) {
        viewModelScope.launch {
            val review = Review(
                userId = "dummyUserId", // replace with actual user
                userName = "Guest User",
                text = text,
                rating = rating
            )
            reviewRepository.addReview(locationId, review)
            // Refresh reviews
            _reviews.value = reviewRepository.getReviewsForLocation(locationId)
        }
    }
}
