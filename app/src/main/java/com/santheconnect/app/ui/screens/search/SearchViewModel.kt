package com.santheconnect.app.ui.screens.search

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.santheconnect.app.data.model.Location
import com.santheconnect.app.data.repository.LocationRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SearchViewModel @Inject constructor(
    private val locationRepository: LocationRepository
) : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _selectedCategory = MutableStateFlow("All")
    val selectedCategory: StateFlow<String> = _selectedCategory.asStateFlow()

    private val allLocations = MutableStateFlow<List<Location>>(emptyList())

    val searchResults: StateFlow<List<Location>> = combine(
        allLocations, _searchQuery, _selectedCategory
    ) { locations, query, category ->
        locations.filter { loc ->
            val matchesQuery = loc.name.contains(query, ignoreCase = true) ||
                    loc.village.contains(query, ignoreCase = true) ||
                    loc.district.contains(query, ignoreCase = true) ||
                    loc.tags.any { it.contains(query, ignoreCase = true) }
            
            val matchesCategory = category == "All" || loc.category.equals(category, ignoreCase = true)

            matchesQuery && matchesCategory
        }
    }.stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    init {
        viewModelScope.launch {
            locationRepository.getLocations().collectLatest {
                allLocations.value = it
            }
        }
    }

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun setCategory(category: String) {
        _selectedCategory.value = category
    }
}
