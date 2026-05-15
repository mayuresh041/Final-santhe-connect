package com.santheconnect.app.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.ui.graphics.vector.ImageVector

sealed class BottomNavItem(val route: String, val icon: ImageVector, val label: String) {
    object Map : BottomNavItem("map", Icons.Default.Map, "Map")
    object Search : BottomNavItem("search", Icons.Default.Search, "Search")
    object Calendar : BottomNavItem("calendar", Icons.Default.DateRange, "Santhes")
    object Profile : BottomNavItem("profile", Icons.Default.Person, "Profile")
}

sealed class Screen(val route: String) {
    object Login : Screen("login")
    object Detail : Screen("detail/{locationId}") {
        fun createRoute(locationId: String) = "detail/$locationId"
    }
    object AddLocation : Screen("add_location")
}
