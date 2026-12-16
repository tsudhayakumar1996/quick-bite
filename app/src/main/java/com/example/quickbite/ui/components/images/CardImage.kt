package com.example.quickbite.ui.components.images

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import com.example.quickbite.ui.theme.Dimen

@Composable
fun CardImage(@DrawableRes image: Int) {
    Image(
        painter = painterResource(image),
        contentDescription = null,   // decorative: the name is right beside it
        modifier = Modifier.size(Dimen.imageMedium)
    )
}