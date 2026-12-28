package com.example.quickbite.ui.navigation

import androidx.navigation.NavController
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavOptionsBuilder

fun NavController.navigateToTab(tab: QuickBiteTab) {

    // val
    val options: NavOptionsBuilder.() -> Unit = {
        popUpTo(graph.findStartDestination().id) { saveState = true }
        launchSingleTop = true
        restoreState = true
    }

    when (tab) {
        QuickBiteTab.Menu -> navigateToMenu(options)
        QuickBiteTab.Orders -> navigateToOrders(options)
        QuickBiteTab.Profile -> navigateToProfile(options)
    }
}