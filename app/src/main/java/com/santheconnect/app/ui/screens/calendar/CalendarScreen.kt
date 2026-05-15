package com.santheconnect.app.ui.screens.calendar

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.santheconnect.app.ui.components.LocationCard

@Composable
fun CalendarScreen(
    onNavigateToDetail: (String) -> Unit,
    viewModel: CalendarViewModel = hiltViewModel()
) {
    val groupedLocations by viewModel.groupedLocations.collectAsState()

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        groupedLocations.forEach { (day, locations) ->
            if (locations.isNotEmpty()) {
                item {
                    Text(
                        text = day,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(vertical = 8.dp)
                    )
                }
                items(locations) { location ->
                    LocationCard(
                        location = location,
                        onClick = { onNavigateToDetail(location.id) }
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                }
            }
        }
    }
}
