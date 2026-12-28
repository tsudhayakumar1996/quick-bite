package com.example.quickbite.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.quickbite.ui.components.common.CartBottomBar
import com.example.quickbite.ui.components.common.QuickBiteTopBar
import com.example.quickbite.ui.navigation.MenuRoute
import com.example.quickbite.ui.navigation.QuickBiteBottomNavBar
import com.example.quickbite.ui.navigation.QuickBiteScreen
import com.example.quickbite.ui.navigation.QuickBiteTab
import com.example.quickbite.ui.navigation.cartNavigation
import com.example.quickbite.ui.navigation.isCart
import com.example.quickbite.ui.navigation.isItemDetail
import com.example.quickbite.ui.navigation.isOrderConfirmed
import com.example.quickbite.ui.navigation.isOrders
import com.example.quickbite.ui.navigation.isProfile
import com.example.quickbite.ui.navigation.itemDetailNavigation
import com.example.quickbite.ui.navigation.menuNavigation
import com.example.quickbite.ui.navigation.navigateToCartRoute
import com.example.quickbite.ui.navigation.navigateToItemDetail
import com.example.quickbite.ui.navigation.navigateToMenu
import com.example.quickbite.ui.navigation.navigateToOrderConfirmed
import com.example.quickbite.ui.navigation.orderConfirmedNavigation
import com.example.quickbite.ui.navigation.ordersNavigation
import com.example.quickbite.ui.navigation.profileNavigation
import com.example.quickbite.ui.viewModel.cart.CartViewModel

@Composable
fun QuickBiteApp(
    cartViewModel: CartViewModel = viewModel(),
    navController: NavHostController = rememberNavController()
) {
    // view model
    val uiState by cartViewModel.uiState.collectAsStateWithLifecycle()

    // val
    val backStackEntry by navController.currentBackStackEntryAsState()
    val destination = backStackEntry?.destination

    val currentScreen = when {
        destination?.isCart() == true -> QuickBiteScreen.Cart
        destination?.isItemDetail() == true -> QuickBiteScreen.ItemDetails
        destination?.isOrderConfirmed() == true -> QuickBiteScreen.OrderPlaced
        destination?.isOrders() == true -> QuickBiteScreen.Orders
        destination?.isProfile() == true -> QuickBiteScreen.Profile
        else -> QuickBiteScreen.Menu
    }
    val currentTab = when {
        destination?.isOrders() == true -> QuickBiteTab.Orders
        destination?.isProfile() == true -> QuickBiteTab.Profile
        else -> QuickBiteTab.Menu
    }
    val shorViewCartForScreens = listOf(QuickBiteScreen.Menu, QuickBiteScreen.ItemDetails)
    val showViewCart = shorViewCartForScreens.contains(currentScreen)
    val showBottomCartBar = uiState.itemCount > 0 && showViewCart

    // cb
    fun tabNavigationRecipe(route: QuickBiteScreen) {
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    Scaffold(modifier = Modifier.fillMaxSize(), topBar = {
        QuickBiteTopBar(
            currentScreen = currentScreen,
            canNavigateBack = navController.previousBackStackEntry != null,
            navigateUp = { navController.navigateUp() })
    }, bottomBar = {
        Column {
            if (showBottomCartBar) {
                CartBottomBar(
                    itemCount = uiState.itemCount,
                    subtotal = uiState.subtotal,
                    onViewCartClicked = navController::navigateToCartRoute
                )
            }
            QuickBiteBottomNavBar(
                currentTab = currentTab, onTabSelected = { tab ->
                    when (tab) {
                        QuickBiteTab.Menu -> tabNavigationRecipe(QuickBiteScreen.Menu)
                        QuickBiteTab.Orders -> tabNavigationRecipe(QuickBiteScreen.Orders)
                        QuickBiteTab.Profile -> tabNavigationRecipe(QuickBiteScreen.Profile)
                    }
                })
        }
    }) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = MenuRoute,
            modifier = Modifier.padding(innerPadding)
        ) {
            menuNavigation(cartViewModel, onItemClick = navController::navigateToItemDetail)
            cartNavigation(
                cartViewModel, onPlaceOrder = { total ->
                    navController.navigateToOrderConfirmed(total) {
                        popUpTo(MenuRoute)
                    }
                })
            itemDetailNavigation(cartViewModel)
            orderConfirmedNavigation(onBackToMenu = {
                navController.navigateToMenu {
                    popUpTo(MenuRoute) {
                        inclusive = true
                    }
                }
            })
            ordersNavigation()
            profileNavigation()
        }
    }
}