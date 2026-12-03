package com.example.android.navigationsample

import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.google.common.truth.Truth.assertThat
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class RegisterScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun testNavigateToMatch() {
        val backStack = NavBackStack<NavKey>(TitleRoute, RegisterRoute)
        composeTestRule.setContent {
            NavigationSampleApp(backStack = backStack)
        }

        composeTestRule.onNodeWithText("sign up").performScrollTo().performClick()

        assertThat(backStack.toList())
            .containsExactly(TitleRoute, RegisterRoute, MatchRoute)
            .inOrder()
    }
}
