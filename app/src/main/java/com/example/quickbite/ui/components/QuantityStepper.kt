package com.example.quickbite.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.example.quickbite.R
import com.example.quickbite.ui.button.SecondaryButton
import com.example.quickbite.ui.button.StepperButton
import com.example.quickbite.ui.layout.HStack
import com.example.quickbite.ui.theme.Dimen
import com.example.quickbite.ui.typography.QuantityText

@Composable
fun QuantityStepper(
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