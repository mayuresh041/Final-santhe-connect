package com.santheconnect.app.ui.screens.calendar

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.santheconnect.app.data.model.Location
import com.santheconnect.app.data.repository.LocationRepository
import com.santheconnect.app.utils.Constants
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CalendarViewModel @Inject constructor(
    private val locationRepository: LocationRepository
) : ViewModel() {

    private val allLocations = MutableStateFlow<List<Location>>(emptyList())

    val groupedLocations: StateFlow<Map<String, List<Location>>> = allLocations.map { locations ->
        val santhes = locations.filter { it.category == "market" }
        val map = mutableMapOf<String, MutableList<Location>>()
        
        Constants.SANTHE_DAYS.forEach { day ->
            map[day] = mutableListOf()
        }
        
        santhes.forEach { loc ->
            loc.santheDays.forEach { day ->
                if (map.containsKey(day)) {
                    map[day]?.add(loc)
                }
            }
        }
        map
    }.stateIn(viewModelScope, SharingStarted.Lazily, emptyMap())

    init {
        viewModelScope.launch {
            locationRepository.getLocations().collectLatest {
                allLocations.value = it
            }
        }
    }
}
