package com.example.quickbite.ui.navigation

import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavOptionsBuilder
import androidx.navigation.compose.composable
import com.example.quickbite.ui.screens.menu.MenuScreen
import com.example.quickbite.ui.viewModel.cart.CartViewModel
import kotlinx.serialization.Serializable

@Serializable
object MenuRoute

fun NavGraphBuilder.menuNavigation(cartViewModel: CartViewModel, onItemClick: (Int) -> Unit) {
    composable<MenuRoute> {

        // val
        val uiState by cartViewModel.uiState.collectAsStateWithLifecycle()

        MenuScreen(
            items = uiState.menuItems,
            quantities = uiState.quantities,
            onAddItem = cartViewModel::addItem,
            onRemoveItem = cartViewModel::removeItem,
            onItemClick = onItemClick
        )
    }
}

fun NavController.navigateToMenu(builder: NavOptionsBuilder.() -> Unit = {}) {
    navigate(MenuRoute, builder)
}

fun NavDestination.isMenu(): Boolean = hasRoute<MenuRoute>()