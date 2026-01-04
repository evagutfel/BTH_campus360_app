package com.example.campus360

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.onNodeWithTag
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import androidx.test.espresso.IdlingPolicies
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.campus360.ui.theme.Campus360Theme
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import java.util.concurrent.TimeUnit

@RunWith(AndroidJUnit4::class)
class MainActivityComposeTest {

    @get:Rule
    val composeRule = createComposeRule()

    @Before
    fun setup() {
        composeRule.setContent {
            Campus360Theme {
                val navController = rememberNavController()
                HomeScreen(navController = navController)
            }
        }
    }

    @Test
    fun homeTitle_isDisplayed() {
        composeRule
            .onNodeWithTag("home_title")
            .assertIsDisplayed()
    }

    @Test
    fun homeButtons_areVisible() {
        composeRule.onNodeWithText("Search for room").assertIsDisplayed()
        composeRule.onNodeWithText("Choose a path").assertIsDisplayed()
        composeRule.onNodeWithText("Points of Interest").assertIsDisplayed()
    }
}
