package com.example.quickbite.ui.navigation

import androidx.navigation.NavController
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavOptionsBuilder
import androidx.navigation.compose.composable
import com.example.quickbite.ui.screens.orders.OrdersScreen
import kotlinx.serialization.Serializable

@Serializable
private object OrdersNavigationRoute

fun NavGraphBuilder.ordersNavigation() {
    composable<OrdersNavigationRoute> { backStackEntry ->
        OrdersScreen()
    }
}

fun NavController.navigateToOrders(builder: NavOptionsBuilder.() -> Unit = {}) {
    navigate(OrdersNavigationRoute, builder)
}

fun NavDestination.isOrders(): Boolean = hasRoute<OrdersNavigationRoute>()