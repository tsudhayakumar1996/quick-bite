package com.example.quickbite.ui.viewModel.cart

import org.junit.Assert.*
import org.junit.Test

class CartViewModelTest {
    private val viewModel = CartViewModel()

    @Test
    fun cartViewModel_AddItem_QuantityIncreases() {
        viewModel.addItem(1)
        viewModel.addItem(1)

        // then
        assertEquals(2, viewModel.uiState.value.quantities[1])
    }

    @Test
    fun cartViewModel_Initialization_CartIsEmpty() {
        val state = viewModel.uiState.value

        // then
        assertTrue(state.quantities.isEmpty())
        assertEquals(0, state.itemCount)
        assertEquals(0, state.subtotal)
        assertEquals(6, state.menuItems.size)
    }

    @Test
    fun cartViewModel_RemoveLastItem_ItemRemovedFromCart() {
        val state = viewModel.uiState.value

        // then
        viewModel.addItem(1)
        viewModel.removeItem(1)
        assertFalse(state.quantities.containsKey(1))
    }

    @Test
    fun cartViewModel_RemoveItemNotInCart_StateUnchanged() {
        viewModel.removeItem(2)

        // then
        val before = viewModel.uiState.value
        val after = viewModel.uiState.value
        assertEquals(before, after)
    }

    @Test
    fun cartViewModel_AddDifferentItems_SubtotalCorrect() {
        // when: 1 burger (₹149) and 2 pizzas (₹199)
        viewModel.addItem(1)
        viewModel.addItem(2)
        viewModel.addItem(2)

        // then
        val state = viewModel.uiState.value
        assertEquals(3, state.itemCount)
        assertEquals(149 + 2 * 199, state.subtotal)
    }

    @Test
    fun cartViewModel_ClearItems_CartIsEmpty() {
        viewModel.addItem(1)
        viewModel.addItem(2)
        viewModel.addItem(3)
        viewModel.clearCart()

        // then
        val state = viewModel.uiState.value
        assertEquals(emptyMap<Int, Int>(), state.quantities)
        assertEquals(0, state.itemCount)
        assertEquals(0, state.subtotal)
        assertEquals(6, state.menuItems.size)
    }
}