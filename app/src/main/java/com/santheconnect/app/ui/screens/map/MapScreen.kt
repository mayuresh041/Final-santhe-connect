package com.santheconnect.app.ui.screens.map

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.*
import com.santheconnect.app.ui.components.DaySelector
import com.santheconnect.app.utils.Constants

@Composable
fun MapScreen(
    onNavigateToDetail: (String) -> Unit,
    onNavigateToAddLocation: () -> Unit,
    viewModel: MapViewModel = hiltViewModel()
) {
    val locations by viewModel.locations.collectAsState()
    val selectedDay by viewModel.selectedDay.collectAsState()

    val karnataka = LatLng(Constants.MAPS_DEFAULT_LAT, Constants.MAPS_DEFAULT_LNG)
    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(karnataka, Constants.MAPS_DEFAULT_ZOOM)
    }

    Box(modifier = Modifier.fillMaxSize()) {
        GoogleMap(
            modifier = Modifier.fillMaxSize(),
            cameraPositionState = cameraPositionState,
            properties = MapProperties(isMyLocationEnabled = false) // Requires permission
        ) {
            locations.forEach { location ->
                val position = LatLng(location.latitude, location.longitude)
                Marker(
                    state = MarkerState(position = position),
                    title = location.name,
                    snippet = location.category,
                    onClick = {
                        onNavigateToDetail(location.id)
                        true
                    }
                )
            }
        }

        // Top overlay for day selector
        Surface(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .fillMaxWidth()
                .padding(top = 16.dp),
            color = MaterialTheme.colorScheme.background.copy(alpha = 0.8f)
        ) {
            Column(modifier = Modifier.padding(vertical = 8.dp)) {
                Text(
                    text = "Filter Santhes by Day",
                    style = MaterialTheme.typography.labelMedium,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
                )
                DaySelector(
                    selectedDay = selectedDay,
                    onDaySelected = { viewModel.setDayFilter(it) }
                )
            }
        }

        FloatingActionButton(
            onClick = onNavigateToAddLocation,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp),
            containerColor = MaterialTheme.colorScheme.primary
        ) {
            Icon(Icons.Default.Add, contentDescription = "Add Location")
        }
    }
}
