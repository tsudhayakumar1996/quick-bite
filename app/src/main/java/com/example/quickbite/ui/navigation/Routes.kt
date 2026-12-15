package com.example.quickbite.ui.navigation

import kotlinx.serialization.Serializable

@Serializable
object MenuRoute

@Serializable
object CartRoute

@Serializable
data class ItemDetailRoute(
    val itemId: Int
)

