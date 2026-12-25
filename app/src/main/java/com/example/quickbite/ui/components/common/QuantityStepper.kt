package com.example.quickbite.ui.components.common

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import com.example.quickbite.R
import com.example.quickbite.ui.components.button.SecondaryButton
import com.example.quickbite.ui.components.button.StepperButton
import com.example.quickbite.ui.components.layout.HStack
import com.example.quickbite.ui.theme.Dimen
import com.example.quickbite.ui.components.typography.QuantityText

@Composable
fun QuantityStepper(
    itemName: String,
    quantity: Int,
    onAdd: () -> Unit,
    onRemove: () -> Unit
) {
    if (quantity == 0) {
        val description = stringResource(R.string.add_item, itemName)
        SecondaryButton(
            text = stringResource(R.string.add),
            onClick = onAdd,
            modifier = Modifier.semantics {
                contentDescription = description
            }
        )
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