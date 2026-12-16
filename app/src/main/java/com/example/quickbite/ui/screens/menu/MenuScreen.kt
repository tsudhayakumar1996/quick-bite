package com.example.quickbite.ui.screens.menu

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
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
import com.example.quickbite.ui.components.card.MenuCard
import com.example.quickbite.ui.components.common.QuantityStepper
import com.example.quickbite.ui.components.images.CardImage
import com.example.quickbite.ui.components.layout.HStack
import com.example.quickbite.ui.components.layout.VStack
import com.example.quickbite.ui.theme.Dimen
import com.example.quickbite.ui.theme.QuickBiteTheme
import com.example.quickbite.ui.components.typography.ItemDescription
import com.example.quickbite.ui.components.typography.ItemTitle
import com.example.quickbite.ui.components.typography.PriceText
import com.example.quickbite.ui.components.typography.SectionTitle

@Composable
fun MenuScreen(
    items: List<MenuItem>,
    quantities: Map<Int, Int>,
    onAddItem: (Int) -> Unit,
    onRemoveItem: (Int) -> Unit,
    onItemClick: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(Dimen.paddingMedium),
        verticalArrangement = Arrangement.spacedBy(Dimen.paddingSmall)
    ) {
        item { MenuHeader() }
        items(items, key = { it.id }) { item ->
            MenuItemCard(
                item = item,
                quantity = quantities[item.id] ?: 0,
                onAdd = { onAddItem(item.id) },
                onRemove = { onRemoveItem(item.id) },
                onItemClick = { onItemClick(item.id) })
        }
    }
}

@Composable
private fun MenuHeader() {
    Column {
        SectionTitle(stringResource(R.string.menu_title))
    }
}

@Composable
fun MenuItemCard(
    item: MenuItem, quantity: Int, onAdd: () -> Unit, onRemove: () -> Unit, onItemClick: () -> Unit
) {
    // val
    val name = stringResource(item.name)
    MenuCard(
        onClick = onItemClick
    ) {
        HStack(
            Modifier.padding(Dimen.paddingMedium)
        ) {
            CardImage(item.image)
            VStack(
                Modifier.weight(1f)
            ) {
                ItemTitle(name)
                ItemDescription(stringResource(item.description))
                HStack {
                    PriceText(item.price)
                    Spacer(Modifier.weight(1f))
                    QuantityStepper(name, quantity, onAdd, onRemove)
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun MenuScreenPreview() {
    QuickBiteTheme {
        MenuScreen(
            items = MenuDataSource.items,
            quantities = mapOf(1 to 2, 3 to 1),   // fake cart, just for the preview
            onAddItem = {},
            onRemoveItem = {},
            onItemClick = {})
    }
}