package com.example.quickbite.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class MenuItem(
    val id: Int,
    @param:StringRes val name: Int,
    @param:StringRes val description: Int,
    @param:DrawableRes val image: Int,
    val price: Int
)
