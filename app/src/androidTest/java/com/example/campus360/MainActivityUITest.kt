package com.example.campus360

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.onNodeWithTag
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class MainActivityComposeTest {

    @get:Rule
    val composeRule = createAndroidComposeRule<MainActivity>()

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
