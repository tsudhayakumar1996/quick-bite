package com.example.quickbite.ui.viewModel.cart

import com.example.quickbite.model.MenuItem

data class CartUIState(
    val menuItems: List<MenuItem> = emptyList(),
    val quantities: Map<Int, Int> = emptyMap(),
) {
    val itemCount: Int
        get() = quantities.values.sum()

    val subtotal: Int
        get() = menuItems.sumOf { it.price * (quantities[it.id] ?: 0) }
}
