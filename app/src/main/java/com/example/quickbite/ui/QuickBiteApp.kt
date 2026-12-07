package com.example.quickbite.ui

import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.quickbite.ui.components.CartBottomBar
import com.example.quickbite.ui.menu.MenuScreen
import com.example.quickbite.ui.viewModel.cart.CartViewModel

@Composable
fun QuickBiteApp(
    cartViewModel: CartViewModel = viewModel()
) {
    // view model
    val uiState by cartViewModel.uiState.collectAsStateWithLifecycle()

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            if (uiState.itemCount > 0) {
                BottomAppBar(
                    windowInsets = WindowInsets.navigationBars
                ) {
                    CartBottomBar(itemCount = uiState.itemCount, subtotal = uiState.subtotal)
                }
            }
        }
    ) { innerPadding ->
        MenuScreen(
            items = uiState.menuItems,
            quantities = uiState.quantities,
            onAddItem = cartViewModel::addItem,
            onRemoveItem = cartViewModel::removeItem,
            modifier = Modifier.padding(innerPadding)
        )
    }
}