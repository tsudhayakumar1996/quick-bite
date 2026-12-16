package com.example.quickbite.ui.screens.item

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.example.quickbite.data.MenuDataSource
import com.example.quickbite.model.MenuItem
import com.example.quickbite.ui.components.card.MenuCard
import com.example.quickbite.ui.components.common.QuantityStepper
import com.example.quickbite.ui.components.images.ItemsDetailsImage
import com.example.quickbite.ui.components.layout.HStack
import com.example.quickbite.ui.components.layout.VStack
import com.example.quickbite.ui.theme.Dimen
import com.example.quickbite.ui.theme.QuickBiteTheme
import com.example.quickbite.ui.components.typography.ItemDescription
import com.example.quickbite.ui.components.typography.ItemTitle
import com.example.quickbite.ui.components.typography.PriceText

@Composable
fun ItemDetailScreen(
    item: MenuItem,
    onAddItem: (Int) -> Unit,
    onRemoveItem: (Int) -> Unit,
    quantity: Int
) {

    // val
    val name = stringResource(item.name)
    val description = stringResource(item.description)
    val price = item.price
    val image = item.image

    MenuCard(
        modifier = Modifier.padding(horizontal = Dimen.paddingSmall)
    ) {
        VStack(
            modifier = Modifier.padding(Dimen.paddingMedium)
        ) {
            HStack(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                ItemsDetailsImage(image)
            }
            ItemTitle(name)
            ItemDescription(description)
            HStack {
                PriceText(price)
                Spacer(Modifier.weight(1f))
                QuantityStepper(
                    name,
                    quantity,
                    onAdd = { onAddItem(item.id) },
                    onRemove = { onRemoveItem(item.id) })
            }
        }
    }
}

@Preview
@Composable
fun ItemDetailScreenPreview() {
    QuickBiteTheme {
        ItemDetailScreen(
            item = MenuDataSource.items[1],
            onRemoveItem = {},
            onAddItem = {}, quantity = 0
        )
    }
}