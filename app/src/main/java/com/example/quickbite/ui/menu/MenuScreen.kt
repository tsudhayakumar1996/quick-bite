package com.example.quickbite.ui.menu

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
//import androidx.compose.foundation.layout.height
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
import com.example.quickbite.ui.button.SecondaryButton
import com.example.quickbite.ui.button.StepperButton
import com.example.quickbite.ui.card.MenuCard
import com.example.quickbite.ui.images.CardImage
import com.example.quickbite.ui.layout.HStack
import com.example.quickbite.ui.layout.VStack
import com.example.quickbite.ui.theme.Dimen
import com.example.quickbite.ui.theme.QuickBiteTheme
//import com.example.quickbite.ui.typography.BrandTitle
import com.example.quickbite.ui.typography.ItemDescription
import com.example.quickbite.ui.typography.ItemTitle
import com.example.quickbite.ui.typography.PriceText
import com.example.quickbite.ui.typography.QuantityText
import com.example.quickbite.ui.typography.SectionTitle
//import com.example.quickbite.ui.typography.Tagline

@Composable
fun MenuScreen(
    items: List<MenuItem>,
    quantities: Map<Int, Int>,
    onAddItem: (Int) -> Unit,
    onRemoveItem: (Int) -> Unit,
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
                onRemove = { onRemoveItem(item.id) }
            )
        }
    }
}

@Composable
private fun MenuHeader() {
    Column {
//        BrandTitle(stringResource(R.string.app_name))
//        Tagline(stringResource(R.string.app_tagline))
//        Spacer(Modifier.height(Dimen.paddingMedium))
        SectionTitle(stringResource(R.string.menu_title))
    }
}

@Composable
fun MenuItemCard(
    item: MenuItem,
    quantity: Int,
    onAdd: () -> Unit,
    onRemove: () -> Unit,
) {
    val name = stringResource(item.name)
    MenuCard {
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

@Composable
private fun QuantityStepper(
    itemName: String,
    quantity: Int,
    onAdd: () -> Unit,
    onRemove: () -> Unit
) {
    if (quantity == 0) {
        SecondaryButton(text = stringResource(R.string.add), onClick = onAdd)
    } else {
        HStack(spacing = Dimen.paddingMedium) {
            StepperButton(
                symbol = "−",
                contentDescription = stringResource(R.string.remove_item, itemName),
                onClick = onRemove,
                outlined = true
            )
            QuantityText(quantity)
            StepperButton(
                symbol = "+",
                contentDescription = stringResource(R.string.add_item, itemName),
                onClick = onAdd
            )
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
            onRemoveItem = {}
        )
    }
}