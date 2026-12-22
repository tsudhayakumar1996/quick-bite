package com.example.quickbite.ui.navigation

import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.example.quickbite.ui.screens.cart.CartScreen
import com.example.quickbite.ui.viewModel.cart.CartViewModel
import kotlinx.serialization.Serializable

@Serializable
private object CartRoute

fun NavGraphBuilder.cartNavigation(cartViewModel: CartViewModel, onPlaceOrder: (total: Int) -> Unit) {
    composable<CartRoute> {
        // val
        val uiState by cartViewModel.uiState.collectAsStateWithLifecycle()

        CartScreen(
            items = uiState.menuItems,
            quantities = uiState.quantities,
            subtotal = uiState.subtotal,
            onPlaceOrder = {
                val total = uiState.subtotal
                cartViewModel.clearCart()
                onPlaceOrder(total)
            }
        )
    }
}

fun NavController.navigateToCartRoute() {
    navigate(CartRoute) { launchSingleTop = true }
}

fun NavDestination.isCart(): Boolean = hasRoute<CartRoute>()