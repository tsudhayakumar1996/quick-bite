package com.example.quickbite.ui.navigation

import androidx.navigation.NavController
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavOptionsBuilder
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.example.quickbite.ui.screens.orderPlaced.OrderPlacedScreen
import kotlinx.serialization.Serializable

@Serializable
private data class OrderConfirmedRoute(val total: Int)

fun NavGraphBuilder.orderConfirmedNavigation(onBackToMenu: () -> Unit) {
    composable<OrderConfirmedRoute> { backStackEntry ->
        // val
        val total = backStackEntry.toRoute<OrderConfirmedRoute>().total

        OrderPlacedScreen(
            total = total,
            onBackToMenu = {
                onBackToMenu()
            }
        )
    }
}

fun NavController.navigateToOrderConfirmed(total: Int, builder: NavOptionsBuilder.() -> Unit = {}) {
    navigate(OrderConfirmedRoute(total), builder)
}

fun NavDestination.isOrderConfirmed(): Boolean = hasRoute<OrderConfirmedRoute>()