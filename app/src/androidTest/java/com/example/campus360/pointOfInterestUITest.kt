package com.example.campus360
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performTextInput
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import androidx.compose.ui.test.performClick

@RunWith(AndroidJUnit4::class)
class PointsOfInterestScreenTest {

    @get:Rule
    val composeRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun backButton_isDisplayed() {
        composeRule.onNodeWithTag("backButtonPOI").assertIsDisplayed()
    }

    @Test
    fun poiSearchButton_isDisplayed() {
        composeRule.onNodeWithTag("SearchButtonPOI").assertIsDisplayed()
    }

    @Test
    fun searchField_canAcceptText(){
        composeRule.onNodeWithTag("SearchButtonPOI").performClick()
        //composeRule.onNodeWithTag("searchFieldPOI")
          //  .performTextInput("RoomA").assertIsDisplayed()

        composeRule.onNodeWithText("RoomA").assertIsDisplayed()
    }

    @Test
    fun goButton_andAddPOIButton_areDisplayed_inRoomDetails() {
        composeRule.onNodeWithTag("SearchButtonPOI").performClick()
        composeRule.onNodeWithText("H220").performClick()

        composeRule.onNodeWithTag("goButtonPOI").assertIsDisplayed()
        composeRule.onNodeWithTag("addPOIbutton").assertIsDisplayed()
    }

    @Test
    fun addPOIButton_addsRoomToFavorites() {
        composeRule.onNodeWithTag("SearchButtonPOI").performClick()
        composeRule.onNodeWithText("H220").performClick()
        composeRule.onNodeWithTag("addPOIbutton").performClick()
        composeRule.onNodeWithText("H220").assertIsDisplayed()
    }

    @Test
    fun poiListItem_displaysText() {
        composeRule.setContent {
            POIListItem(iconRes = R.drawable.star_icon, name = "Reception") {}
        }

        composeRule.onNodeWithText("Reception").assertIsDisplayed()
    }

    @Test
    fun poiListItem_click_invokesCallback() {
        var clicked = false

        composeRule.setContent {
            POIListItem(iconRes = R.drawable.star_icon, name = "Reception") {
                clicked = true
            }
        }

        composeRule.onNodeWithTag("poiItem_Reception").performClick()

        // Verify the click callback was invoked
        assert(clicked)
    }



}
