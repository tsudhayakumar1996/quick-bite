package com.example.quickbite

import androidx.activity.ComponentActivity
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.navigation.compose.ComposeNavigator
import androidx.navigation.testing.TestNavHostController
import com.example.quickbite.ui.QuickBiteApp
import com.example.quickbite.ui.navigation.isItemDetail
import com.example.quickbite.ui.navigation.isMenu
import com.example.quickbite.ui.theme.QuickBiteTheme
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test

class QuickBiteNavigationTest {

    private lateinit var navController: TestNavHostController

    @get:Rule
    val composeTestRule = createAndroidComposeRule<ComponentActivity>()

    @Before
    fun setUp() {
        composeTestRule.setContent {
            navController = TestNavHostController(LocalContext.current).apply {
                navigatorProvider.addNavigator(ComposeNavigator())
            }
            QuickBiteTheme {
                QuickBiteApp(navController = navController)
            }
        }
    }

    @Test
    fun app_startsOnMenu() {
        assertTrue(navController.currentDestination?.isMenu() == true)
    }

    @Test
    fun tapMenuItem_opensItemDetail() {
        val biryani = composeTestRule.activity.getString(R.string.item_biryani_name)
        composeTestRule.onNodeWithText(biryani).performClick()
        assertTrue(navController.currentDestination?.isItemDetail() == true)
    }
}