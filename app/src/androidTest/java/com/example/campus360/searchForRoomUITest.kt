package com.example.campus360
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performTextInput
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import androidx.compose.ui.test.performClick

@RunWith(AndroidJUnit4::class)
class SearchForRoomScreenTest {

    @get:Rule
    val composeRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun backButton_isDisplayed() {
        composeRule.onNodeWithTag("backButton").assertIsDisplayed()
    }

    @Test
    fun inputField_andSearchButton_areDisplayed() {
        composeRule.onNodeWithTag("roomInput").assertIsDisplayed()
        composeRule.onNodeWithTag("searchButton").assertIsDisplayed()
    }

    @Test
    fun enteringInvalidRoom_showsError() {
        composeRule.onNodeWithTag("roomInput").performTextInput("FakeRoom")
        composeRule.onNodeWithTag("searchButton").performClick()

        composeRule.onNodeWithText("Room \"FakeRoom\" doesn't exist").assertIsDisplayed()
    }

    @Test
    fun enteringValidRoom_showsResult() {

        composeRule.onNodeWithTag("roomInput").performTextInput("H20")
        composeRule.onNodeWithTag("searchButton").performClick()

        composeRule.onNodeWithText("H220").assertIsDisplayed()
        composeRule.onNodeWithText("Building").assertIsDisplayed()
        composeRule.onNodeWithText("Floor").assertIsDisplayed()
        composeRule.onNodeWithText("Wheelchair accessible").assertIsDisplayed()
        composeRule.onNodeWithText("Size").assertIsDisplayed()
        composeRule.onNodeWithText("Type").assertIsDisplayed()
    }
    @Test
    fun infoRow_displaysLabelAndValue() {
        composeRule.setContent {
            InfoRow(label = "Building", value = "J")
        }

        // Check the label
        composeRule.onNodeWithText("Building").assertIsDisplayed()

        // Check the value
        composeRule.onNodeWithText("J").assertIsDisplayed()
    }

    @Test
    fun infoRow_withCustomLabelAndValue() {
        composeRule.setContent {
            InfoRow(label = "Floor", value = "1")
        }

        composeRule.onNodeWithText("Floor").assertIsDisplayed()
        composeRule.onNodeWithText("1").assertIsDisplayed()
    }
}
