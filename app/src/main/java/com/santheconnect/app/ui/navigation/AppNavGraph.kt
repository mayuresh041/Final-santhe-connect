package com.santheconnect.app.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.santheconnect.app.ui.screens.map.MapScreen
import com.santheconnect.app.ui.screens.search.SearchScreen
import com.santheconnect.app.ui.screens.calendar.CalendarScreen
import com.santheconnect.app.ui.screens.profile.ProfileScreen
import com.santheconnect.app.ui.screens.auth.LoginScreen
import com.santheconnect.app.ui.screens.addlocation.AddLocationScreen
import com.santheconnect.app.ui.screens.detail.DetailScreen

@Composable
fun AppNavGraph() {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val bottomNavItems = listOf(
        BottomNavItem.Map,
        BottomNavItem.Search,
        BottomNavItem.Calendar,
        BottomNavItem.Profile
    )

    val showBottomBar = currentRoute in bottomNavItems.map { it.route }

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                NavigationBar {
                    bottomNavItems.forEach { item ->
                        NavigationBarItem(
                            icon = { Icon(item.icon, contentDescription = item.label) },
                            label = { Text(item.label) },
                            selected = currentRoute == item.route,
                            onClick = {
                                navController.navigate(item.route) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            }
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Login.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Screen.Login.route) {
                LoginScreen(
                    onLoginSuccess = {
                        navController.navigate(BottomNavItem.Map.route) {
                            popUpTo(Screen.Login.route) { inclusive = true }
                        }
                    }
                )
            }
            composable(BottomNavItem.Map.route) {
                MapScreen(
                    onNavigateToDetail = { id -> navController.navigate(Screen.Detail.createRoute(id)) },
                    onNavigateToAddLocation = { navController.navigate(Screen.AddLocation.route) }
                )
            }
            composable(BottomNavItem.Search.route) {
                SearchScreen(
                    onNavigateToDetail = { id -> navController.navigate(Screen.Detail.createRoute(id)) }
                )
            }
            composable(BottomNavItem.Calendar.route) {
                CalendarScreen(
                    onNavigateToDetail = { id -> navController.navigate(Screen.Detail.createRoute(id)) }
                )
            }
            composable(BottomNavItem.Profile.route) {
                ProfileScreen(
                    onSignOut = {
                        navController.navigate(Screen.Login.route) {
                            popUpTo(0) // clear back stack
                        }
                    }
                )
            }
            composable(Screen.Detail.route) { backStackEntry ->
                val locationId = backStackEntry.arguments?.getString("locationId") ?: ""
                DetailScreen(
                    locationId = locationId,
                    onNavigateBack = { navController.popBackStack() }
                )
            }
            composable(Screen.AddLocation.route) {
                AddLocationScreen(
                    onNavigateBack = { navController.popBackStack() },
                    onSuccess = { navController.popBackStack() }
                )
            }
        }
    }
}
