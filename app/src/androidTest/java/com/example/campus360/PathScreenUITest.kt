package com.example.campus360
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performTextInput
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import androidx.compose.ui.test.performClick
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController
import com.example.campus360.data.viewmodel.NavigationViewModel
import com.example.campus360.ui.theme.Campus360Theme
import org.junit.Before

@RunWith(AndroidJUnit4::class)
class PathScreenTest {

    @get:Rule
    val composeRule = createComposeRule()

    @Before
    fun setup() {
        composeRule.setContent {
            Campus360Theme {
                val navController = rememberNavController()
                val navigationViewModel: NavigationViewModel = viewModel()

                PathScreen(navController = navController, navigationViewModel = navigationViewModel)
            }
        }
    }
    @Test
    fun backButton_isDisplayed() {
        composeRule
            .onNodeWithTag("backButtonPath")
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
