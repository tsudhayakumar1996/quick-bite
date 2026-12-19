package com.example.quickbite.ui.navigation

import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavOptionsBuilder
import androidx.navigation.compose.composable
import com.example.quickbite.ui.screens.orderPlaced.OrderPlacedScreen
import com.example.quickbite.ui.viewModel.cart.CartViewModel
import kotlinx.serialization.Serializable

@Serializable
object OrderConfirmedRoute

fun NavGraphBuilder.orderConfirmedNavigation(cartViewModel: CartViewModel, onBackToMenu: () -> Unit) {
    composable<OrderConfirmedRoute> {

        // state
        val uiState by cartViewModel.uiState.collectAsStateWithLifecycle()

        OrderPlacedScreen(
            total = uiState.subtotal,
            onBackToMenu = {
                cartViewModel.clearCart()
                onBackToMenu()
            }
        )
    }
}

fun NavController.navigateToOrderConfirmed(builder: NavOptionsBuilder.() -> Unit = {}) {
    navigate(OrderConfirmedRoute, builder)
}

fun NavDestination.isOrderConfirmed(): Boolean = hasRoute<OrderConfirmedRoute>()