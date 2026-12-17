package com.example.quickbite.ui.screens.cart

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.example.quickbite.R
import com.example.quickbite.data.MenuDataSource
import com.example.quickbite.model.MenuItem
import com.example.quickbite.ui.components.button.PrimaryButton
import com.example.quickbite.ui.components.card.MenuCard
import com.example.quickbite.ui.components.layout.HStack
import com.example.quickbite.ui.components.typography.BodyText
import com.example.quickbite.ui.components.typography.ItemTitle
import com.example.quickbite.ui.components.typography.PriceText
import com.example.quickbite.ui.components.typography.QuantityText
import com.example.quickbite.ui.components.typography.SectionTitle
import com.example.quickbite.ui.theme.Dimen
import com.example.quickbite.ui.theme.QuickBiteTheme

@Composable
fun CartScreen(
    items: List<MenuItem>,
    quantities: Map<Int, Int>,
    subtotal: Int,
    modifier: Modifier = Modifier,
    onPlaceOrder: () -> Unit
) {
    val cartItems = items.filter { quantities.containsKey(it.id) }

    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(Dimen.paddingMedium),
        verticalArrangement = Arrangement.spacedBy(Dimen.paddingSmall)
    ) {
        item { SectionTitle(stringResource(R.string.cart_title)) }

        if (cartItems.isEmpty()) {
            item { BodyText(stringResource(R.string.cart_empty)) }
        } else {
            items(cartItems, key = { it.id }) { item ->
                CartItemRow(item = item, quantity = quantities[item.id] ?: 0)
            }
            item { SubtotalRow(subtotal) }
            item {
                HStack {
                    Spacer(modifier = Modifier.weight(1f))
                    PrimaryButton(
                        text = stringResource(R.string.checkout),
                        onClick = onPlaceOrder
                    )
                }
            }
        }
    }
}

@Composable
private fun CartItemRow(item: MenuItem, quantity: Int) {
    MenuCard {
        HStack(Modifier.padding(Dimen.paddingMedium)) {
            ItemTitle(stringResource(item.name), Modifier.weight(1f))
            QuantityText(quantity)
            PriceText(item.price * quantity)
        }
    }
}

@Composable
private fun SubtotalRow(subtotal: Int) {
    HStack(
        Modifier
            .fillMaxWidth()
            .padding(top = Dimen.paddingMedium)
    ) {
        SectionTitle(stringResource(R.string.subtotal), Modifier.weight(1f))
        PriceText(subtotal)
    }

}

@Preview(showBackground = true, name = "Cart with items")
@Composable
private fun CartScreenPreview() {
    QuickBiteTheme {
        CartScreen(
            items = MenuDataSource.items,
            quantities = mapOf(1 to 2, 3 to 1),
            subtotal = 149 * 2 + 249,
            onPlaceOrder = {})
    }
}

@Preview(showBackground = true, name = "Empty cart")
@Composable
private fun EmptyCartScreenPreview() {
    QuickBiteTheme {
        CartScreen(
            items = MenuDataSource.items,
            quantities = emptyMap(),
            subtotal = 0,
            onPlaceOrder = {})
    }
}