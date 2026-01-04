package com.example.campus360
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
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
class PointsOfInterestScreenTest {

    @get:Rule
    val composeRule = createComposeRule()

    @Before
    fun setup() {
        composeRule.setContent {
            Campus360Theme {
                val navController = rememberNavController()
                val navigationViewModel: NavigationViewModel = viewModel()

                PointsOfInterestScreen(navController = navController, navigationViewModel = navigationViewModel)
            }
        }
    }
    @Test
    fun backButton_isDisplayed() {
        composeRule.onNodeWithTag("backButtonPOI").assertIsDisplayed()
    }

    @Test
    fun poiSearchButton_isDisplayed() {
        composeRule.onNodeWithTag("searchButtonPOI").assertIsDisplayed()
    }
    @Test
    fun searchField_Displayed()
    { composeRule.onNodeWithTag("searchButtonPOI").performClick()
      composeRule.onNodeWithTag("SearchFieldPOI").assertIsDisplayed()}
}
