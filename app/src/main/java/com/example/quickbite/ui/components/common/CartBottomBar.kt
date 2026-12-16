package com.example.quickbite.ui.components.common

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import com.example.quickbite.R
import com.example.quickbite.ui.components.button.PrimaryButton
import com.example.quickbite.ui.components.layout.HStack
import com.example.quickbite.ui.theme.Dimen
import com.example.quickbite.ui.components.typography.BodyText
import com.example.quickbite.ui.components.typography.PriceText

@Composable
fun CartBottomBar(
    itemCount: Int, subtotal: Int, onViewCartClicked: () -> Unit, showViewCart: Boolean
) {
    BottomAppBar(
        windowInsets = WindowInsets.navigationBars,
        containerColor = MaterialTheme.colorScheme.primaryContainer
    ) {
        HStack(
            modifier = Modifier
                .fillMaxWidth()
                .padding(Dimen.paddingSmall)
        ) {
            BodyText(pluralStringResource(R.plurals.cart_item_count, itemCount, itemCount))
            PriceText(subtotal)
            Spacer(modifier = Modifier.weight(1f))
            if (showViewCart) {
                PrimaryButton(
                    text = stringResource(R.string.view_cart), onClick = onViewCartClicked
                )
            }
        }
    }
}