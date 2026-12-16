package com.example.quickbite.ui.navigation

import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.example.quickbite.ui.screens.item.ItemDetailScreen
import com.example.quickbite.ui.viewModel.cart.CartViewModel
import kotlinx.serialization.Serializable

@Serializable
private data class ItemDetailRoute(val itemId: Int)

fun NavGraphBuilder.itemDetailNavigation(cartViewModel: CartViewModel) {
    composable<ItemDetailRoute> { backStackEntry ->
        val itemId = backStackEntry.toRoute<ItemDetailRoute>().itemId
        val uiState by cartViewModel.uiState.collectAsStateWithLifecycle()
        val item = uiState.menuItems.first { it.id == itemId }

        ItemDetailScreen(
            item = item,
            quantity = uiState.quantities[itemId] ?: 0,
            onAddItem = cartViewModel::addItem,
            onRemoveItem = cartViewModel::removeItem
        )
    }
}

fun NavController.navigateToItemDetail(itemId: Int) {
    navigate(ItemDetailRoute(itemId))
}

fun NavDestination.isItemDetail(): Boolean = hasRoute<ItemDetailRoute>()