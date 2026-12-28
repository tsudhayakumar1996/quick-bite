package com.example.quickbite.ui.navigation

import androidx.annotation.StringRes
import com.example.quickbite.R

enum class QuickBiteScreen(@param:StringRes val title: Int) {
    Menu(title = R.string.app_name),
    Cart(title = R.string.cart_title),
    ItemDetails(title = R.string.item_details),
    OrderPlaced(title = R.string.order_placed),
    Orders(title = R.string.orders),
    Profile(title = R.string.profile)
}