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
class PathScreenTest {

    @get:Rule
    val composeRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun backButton_isDisplayed() {
        composeRule
            .onNodeWithTag("backButton")
            .assertIsDisplayed()
    }

    @Test
    fun inputFields_areDisplayed() {
        composeRule.onNodeWithTag("startRoomFieldPath").assertIsDisplayed()
        composeRule.onNodeWithTag("destinationRoomFieldPath").assertIsDisplayed()
    }

    @Test
    fun goButton_isDisplayed() {
        composeRule.onNodeWithTag("goButtonPath").assertIsDisplayed()
    }

    @Test
    fun wheelchairSwitch_isDisplayed() {
        composeRule.onNodeWithText("Wheelchair-bound?").assertIsDisplayed()
    }

    @Test
    fun enteringInvalidRooms_showsError() {
        composeRule.onNodeWithTag("startRoomFieldPath").performTextInput("FakeRoom1")
        composeRule.onNodeWithTag("destinationRoomFieldPath").performTextInput("FakeRoom2")


        composeRule.onNodeWithTag("goButtonPath").performClick()

        composeRule.onNodeWithText("Rooms \"FakeRoom1\" and \"FakeRoom2\" don't exist")
            .assertIsDisplayed()
    }

    @Test
    fun enteringValidRooms_showsPathResult() {
        composeRule.onNodeWithTag("startRoomFieldPath").performTextInput("H220")
        composeRule.onNodeWithTag("destinationRoomFieldPath").performTextInput("J1620")
        composeRule.onNodeWithTag("goButtonPath").performClick()

        //composeRule.waitUntilExists(hasText("Path Found"), timeoutMillis = 2000)

        composeRule.onNodeWithText("Path Found").assertIsDisplayed()
        composeRule.onNodeWithText("Path found from \"H220\" to \"J1620\"!").assertIsDisplayed()
    }
}
