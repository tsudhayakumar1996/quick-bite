package com.example.quickbite

import android.util.Log
import androidx.activity.ComponentActivity
import androidx.annotation.StringRes
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.navigation.compose.ComposeNavigator
import androidx.navigation.testing.TestNavHostController
import com.example.quickbite.ui.QuickBiteApp
import com.example.quickbite.ui.navigation.isCart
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

    private fun str(@StringRes id: Int, vararg args: Any) =
        composeTestRule.activity.getString(id, *args)

    private fun onNodeWithText(text: String) = composeTestRule.onNodeWithText(text)
    private fun onNodeWithContentDescription(text: String) = composeTestRule.onNodeWithContentDescription(text)


    @Test
    fun app_startsOnMenu() {
        assertTrue(navController.currentDestination?.isMenu() == true)
    }

    @Test
    fun tapMenuItem_opensItemDetail() {
        val biryani = str(R.string.item_biryani_name)
        onNodeWithText(biryani).performClick()
        assertTrue(navController.currentDestination?.isItemDetail() == true)
        onNodeWithText(biryani).assertIsDisplayed()
    }

    @Test
    fun addItem_thenViewCart_opensCart() {
        val biryani = str(R.string.item_biryani_name)
        Log.d("Quick bite test", "Looking for $biryani")

        // flow = Add button -> item stepper + button -> view cart button -> cart screen

        // Add button click
        onNodeWithText(str(R.string.item_biryani_name))
            .performClick()

        // + button click
        onNodeWithContentDescription(str(R.string.add_item, biryani))
            .performClick()

        // bottom bar appears check
        onNodeWithText(str(R.string.view_cart))
            .performClick()

        // navigated to cart screen check
        assertTrue(navController.currentDestination?.isCart() == true)
    }
}