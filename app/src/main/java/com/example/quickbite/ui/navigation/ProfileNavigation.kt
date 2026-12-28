package com.example.quickbite.ui.navigation

import androidx.navigation.NavController
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavOptionsBuilder
import androidx.navigation.compose.composable
import com.example.quickbite.ui.screens.profile.ProfileScreen
import kotlinx.serialization.Serializable

@Serializable
private object ProfileNavigationRoute

fun NavGraphBuilder.profileNavigation() {
    composable<ProfileNavigationRoute> { backStackEntry ->
        ProfileScreen()
    }
}

fun NavController.navigateToProfile(builder: NavOptionsBuilder.() -> Unit = {}) {
    navigate(ProfileNavigationRoute, builder)
}

fun NavDestination.isProfile(): Boolean = hasRoute<ProfileNavigationRoute>()