package com.example.quickbite

import androidx.activity.ComponentActivity
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.navigation.compose.ComposeNavigator
import androidx.navigation.testing.TestNavHostController
import com.example.quickbite.ui.QuickBiteApp
import com.example.quickbite.ui.navigation.isMenu
import com.example.quickbite.ui.theme.QuickBiteTheme
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test

class QuickBiteNavigationTest {

    private lateinit var navController: TestNavHostController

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

    @get:Rule
    val composeTestRule = createAndroidComposeRule<ComponentActivity>()

    @Test
    fun app_startsOnMenu() {
        assertTrue(navController.currentDestination?.isMenu() == true)
    }
}