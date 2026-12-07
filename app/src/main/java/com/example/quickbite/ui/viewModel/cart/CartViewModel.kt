package com.example.quickbite.ui.viewModel.cart

import androidx.lifecycle.ViewModel
import com.example.quickbite.data.MenuDataSource
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class CartViewModel: ViewModel() {
    private val _uiState = MutableStateFlow(CartUIState(menuItems = MenuDataSource.items))
    val uiState: StateFlow<CartUIState> = _uiState.asStateFlow()

    fun addItem (itemId: Int) {
        _uiState.update {
            state ->
                val current = state.quantities[itemId] ?: 0
                val newQuantities = itemId to current + 1
                state.copy(quantities = state.quantities + newQuantities)
        }
    }

    fun removeItem(itemId: Int) {
        _uiState.update { state ->
            val current = state.quantities[itemId] ?: return@update state
            val newQuantities =
                if (current <= 1) state.quantities - itemId
                else state.quantities + (itemId to (current - 1))
            state.copy(quantities = newQuantities)
        }
    }

    fun clearCart() {
        _uiState.update { state ->
            state.copy(quantities = emptyMap())
        }
    }
}