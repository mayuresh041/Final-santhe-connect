package com.santheconnect.app.ui.screens.map

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.santheconnect.app.data.model.Location
import com.santheconnect.app.data.repository.LocationRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import java.util.Calendar
import java.util.Locale
import javax.inject.Inject

@HiltViewModel
class MapViewModel @Inject constructor(
    private val locationRepository: LocationRepository
) : ViewModel() {

    private val _locations = MutableStateFlow<List<Location>>(emptyList())
    val locations: StateFlow<List<Location>> = _locations.asStateFlow()

    private val _selectedDay = MutableStateFlow("")
    val selectedDay: StateFlow<String> = _selectedDay.asStateFlow()

    init {
        // Set default day to today
        val calendar = Calendar.getInstance()
        val dayFormat = java.text.SimpleDateFormat("EEEE", Locale.ENGLISH)
        val today = dayFormat.format(calendar.time)
        _selectedDay.value = today

        viewModelScope.launch {
            locationRepository.getLocations().collectLatest { list ->
                filterLocations(list, _selectedDay.value)
            }
        }

        refreshData()
    }

    private fun refreshData() {
        viewModelScope.launch {
            locationRepository.refreshLocations()
        }
    }

    fun setDayFilter(day: String) {
        _selectedDay.value = day
        // Re-trigger flow collection manually or rely on StateFlow combination
        viewModelScope.launch {
            locationRepository.getLocations().collectLatest { list ->
                filterLocations(list, day)
            }
        }
    }

    private fun filterLocations(allLocations: List<Location>, day: String) {
        _locations.value = allLocations.filter {
            it.santheDays.contains(day) || it.category != "market" // show non-markets always, or adjust logic
        }
    }
}
