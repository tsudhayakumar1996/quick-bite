package com.example.quickbite.data

import com.example.quickbite.R
import com.example.quickbite.model.MenuItem

object MenuDataSource {
    val items = listOf(
        MenuItem(1, R.string.item_burger_name, R.string.item_burger_desc, R.drawable.img_burger, 149),
        MenuItem(2, R.string.item_pizza_name, R.string.item_pizza_desc, R.drawable.img_pizza, 199),
        MenuItem(3, R.string.item_biryani_name, R.string.item_biryani_desc, R.drawable.img_biryani, 249),
        MenuItem(4, R.string.item_dosa_name, R.string.item_dosa_desc, R.drawable.img_dosa, 99),
        MenuItem(5, R.string.item_cold_coffee_name, R.string.item_cold_coffee_desc, R.drawable.img_cold_coffee, 129),
        MenuItem(6, R.string.item_ice_cream_name, R.string.item_ice_cream_desc, R.drawable.img_ice_cream, 89),
    )
}