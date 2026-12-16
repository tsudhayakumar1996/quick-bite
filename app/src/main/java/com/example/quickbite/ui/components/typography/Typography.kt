package com.example.quickbite.ui.components.typography

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import com.example.quickbite.R

@Composable
fun BrandTitle(text: String, modifier: Modifier = Modifier) {
    Text(
        text = text,
        modifier = modifier,
        style = MaterialTheme.typography.displayLarge,   // try displayMedium if it's too big
        color = MaterialTheme.colorScheme.primary
    )
}

@Composable
fun Tagline(text: String, modifier: Modifier = Modifier) {
    Text(
        text = text,
        modifier = modifier,
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant
    )
}

@Composable
fun SectionTitle(text: String, modifier: Modifier = Modifier) {
    Text(
        text = text,
        modifier = modifier,
        style = MaterialTheme.typography.titleLarge
    )
}

@Composable
fun ItemTitle(text: String, modifier: Modifier = Modifier) {
    Text(
        text = text,
        modifier = modifier,
        style = MaterialTheme.typography.titleMedium
    )
}

@Composable
fun ItemDescription(text: String, modifier: Modifier = Modifier) {
    Text(
        text = text,
        modifier = modifier,
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        maxLines = 2,
        overflow = TextOverflow.Ellipsis
    )
}

@Composable
fun PriceText(amount: Int, modifier: Modifier = Modifier) {
    Text(
        text = stringResource(R.string.price, amount),
        modifier = modifier,
        style = MaterialTheme.typography.titleMedium,
        color = MaterialTheme.colorScheme.primary
    )
}

@Composable
fun BodyText(
    text: String,
    modifier: Modifier = Modifier,
    textAlign: TextAlign? = null
) {
    Text(
        text = text,
        modifier = modifier,
        style = MaterialTheme.typography.bodyMedium,
        textAlign = textAlign
    )
}

@Composable
fun QuantityText(quantity: Int, modifier: Modifier = Modifier) {
    Text(
        text = quantity.toString(),
        modifier = modifier,
        style = MaterialTheme.typography.titleMedium
    )
}

@Composable
fun ButtonLabel(text: String, modifier: Modifier = Modifier) {
    Text(text = text, modifier = modifier)   // no style: the button's style is inherited
}