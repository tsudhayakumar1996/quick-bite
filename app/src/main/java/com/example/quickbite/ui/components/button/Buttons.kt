package com.example.quickbite.ui.components.button

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.example.quickbite.ui.components.typography.ButtonLabel

@Composable
fun PrimaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true
) {
    Button(onClick = onClick, modifier = modifier, enabled = enabled) {
        ButtonLabel(text)
    }
}

@Composable
fun SecondaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true
) {
    FilledTonalButton(onClick = onClick, modifier = modifier, enabled = enabled) {
        ButtonLabel(text)
    }
}

@Composable
fun StepperButton(
    symbol: String,
    contentDescription: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    outlined: Boolean = false
) {
    val buttonModifier = modifier.size(36.dp)
    val padding = PaddingValues(0.dp)
    val label = @Composable {
        ButtonLabel(
            text = symbol,
            modifier = Modifier.semantics { this.contentDescription = contentDescription }
        )
    }
    if (outlined) {
        OutlinedButton(onClick = onClick, modifier = buttonModifier, contentPadding = padding) { label() }
    } else {
        FilledTonalButton(onClick = onClick, modifier = buttonModifier, contentPadding = padding) { label() }
    }
}