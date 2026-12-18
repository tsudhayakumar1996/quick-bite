package com.example.quickbite.ui.screens.orderPlaced

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.example.quickbite.R
import com.example.quickbite.ui.components.button.PrimaryButton
import com.example.quickbite.ui.components.layout.VStack
import com.example.quickbite.ui.components.typography.BodyText
import com.example.quickbite.ui.components.typography.SectionTitle
import com.example.quickbite.ui.theme.Dimen
import com.example.quickbite.ui.theme.QuickBiteTheme

@Composable
fun OrderPlacedScreen(
    total: Int,
    onBackToMenu: () -> Unit,
    modifier: Modifier = Modifier
) {
    VStack(
        modifier = modifier
            .fillMaxSize()
            .padding(Dimen.paddingMedium),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalAlignment = Alignment.CenterVertically
    ) {
        SectionTitle(text = stringResource(R.string.order_placed))
        BodyText(text = stringResource(R.string.on_its_way))
        BodyText(stringResource(R.string.order_total, total))
        PrimaryButton(
            text = stringResource(R.string.back_to_menu),
            onClick = onBackToMenu
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun OrderPlacedScreenPreview() {
    QuickBiteTheme {
        OrderPlacedScreen(total = 547, onBackToMenu = {})
    }
}