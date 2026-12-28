package com.example.quickbite.ui.navigation

import androidx.annotation.StringRes
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import com.example.quickbite.R

enum class QuickBiteTab(@param:StringRes val label: Int, val icon: ImageVector) {
    Menu(R.string.tab_menu, Icons.Filled.Home), Orders(
        R.string.tab_orders,
        Icons.AutoMirrored.Filled.List
    ),
    Profile(R.string.tab_profile, Icons.Filled.Person)
}

@Composable
fun QuickBiteBottomNavBar(
    currentTab: QuickBiteTab, onTabSelected: (QuickBiteTab) -> Unit
) {
    NavigationBar {
        QuickBiteTab.entries.forEach { tab ->
            NavigationBarItem(
                selected = currentTab == tab,
                onClick = { onTabSelected(tab) },
                icon = { Icon(tab.icon, contentDescription = null) },
                label = { Text(stringResource(tab.label)) })
        }
    }
}