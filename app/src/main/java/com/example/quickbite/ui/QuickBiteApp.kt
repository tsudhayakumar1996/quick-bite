package com.example.quickbite.ui

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.quickbite.ui.cart.CartScreen
import com.example.quickbite.ui.components.CartBottomBar
import com.example.quickbite.ui.item.ItemDetailsScreen
import com.example.quickbite.ui.menu.MenuScreen
import com.example.quickbite.ui.navigation.CartRoute
import com.example.quickbite.ui.navigation.ItemDetailRoute
import com.example.quickbite.ui.navigation.MenuRoute
import com.example.quickbite.ui.navigation.QuickBiteScreen
import com.example.quickbite.ui.navigation.QuickBiteTopBar
import com.example.quickbite.ui.viewModel.cart.CartViewModel

@Composable
fun QuickBiteApp(
    cartViewModel: CartViewModel = viewModel()
) {
    // view model
    val uiState by cartViewModel.uiState.collectAsStateWithLifecycle()

    // val
    val navController: NavHostController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val destination = backStackEntry?.destination

    val currentScreen = when {
        destination?.hasRoute<CartRoute>() == true -> QuickBiteScreen.Cart
        destination?.hasRoute<ItemDetailRoute>() == true -> QuickBiteScreen.ItemDetails
        else -> QuickBiteScreen.Menu
    }
    val showViewCart = currentScreen != QuickBiteScreen.Cart

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            QuickBiteTopBar(
                currentScreen = currentScreen,
                canNavigateBack = navController.previousBackStackEntry != null,
                navigateUp = { navController.navigateUp() }
            )
        },
        bottomBar = {
            if (uiState.itemCount > 0) {
                CartBottomBar(
                    itemCount = uiState.itemCount,
                    subtotal = uiState.subtotal,
                    onViewCartClicked = {
                        navController.navigate(CartRoute)
                        { launchSingleTop = true }
                    },
                    showViewCart = showViewCart
                )

            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = MenuRoute,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable<MenuRoute> {
                MenuScreen(
                    items = uiState.menuItems,
                    quantities = uiState.quantities,
                    onAddItem = cartViewModel::addItem,
                    onRemoveItem = cartViewModel::removeItem,
                    onItemClick = {
                        navController.navigate(ItemDetailRoute(it))
                    }
                )
            }
            composable<CartRoute> {
                CartScreen(
                    items = uiState.menuItems,
                    quantities = uiState.quantities,
                    subtotal = uiState.subtotal
                )
            }
            composable<ItemDetailRoute> { backStackEntry ->
                // val
                val route = backStackEntry.toRoute<ItemDetailRoute>()
                val itemId = route.itemId
                val item = uiState.menuItems.first { it.id == itemId }
                val quantity = uiState.quantities[itemId] ?: 0

                ItemDetailsScreen(
                    item = item,
                    onAddItem = cartViewModel::addItem,
                    onRemoveItem = cartViewModel::removeItem,
                    quantity = quantity
                )
            }
        }
    }
}