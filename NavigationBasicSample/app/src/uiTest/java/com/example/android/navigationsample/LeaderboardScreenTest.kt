package com.example.android.navigationsample

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.google.common.truth.Truth.assertThat
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class LeaderboardScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun testNavigateToProfile() {
        val backStack = NavBackStack<NavKey>(TitleRoute, LeaderboardRoute)
        composeTestRule.setContent {
            NavigationSampleApp(backStack = backStack)
        }

        composeTestRule.onNodeWithText("Flo").performClick()

        assertThat(backStack.toList())
            .containsExactly(TitleRoute, LeaderboardRoute, UserProfileRoute("Flo"))
            .inOrder()
        composeTestRule.onNodeWithText("Flo").assertIsDisplayed()
    }
}
