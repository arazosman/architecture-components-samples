/*
 * Copyright 2026, The Android Open Source Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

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
class GameFlowNavigationTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun winningFlow_popsInGameAndReturnsToMatch() {
        val backStack = NavBackStack<NavKey>(TitleRoute, RegisterRoute, MatchRoute)
        composeTestRule.setContent {
            NavigationSampleApp(backStack = backStack)
        }

        composeTestRule.onNodeWithText("Start").performClick()
        assertThat(backStack.toList())
            .containsExactly(TitleRoute, RegisterRoute, MatchRoute, InGameRoute)
            .inOrder()

        composeTestRule.onNodeWithText("42").performClick()
        assertThat(backStack.toList())
            .containsExactly(TitleRoute, RegisterRoute, MatchRoute, ResultsWinnerRoute)
            .inOrder()

        composeTestRule.onNodeWithText("Next Match").performClick()
        assertThat(backStack.toList())
            .containsExactly(TitleRoute, RegisterRoute, MatchRoute)
            .inOrder()
    }

    @Test
    fun winnerToLeaderboard_popsUpToTitle() {
        val backStack = NavBackStack<NavKey>(
            TitleRoute,
            RegisterRoute,
            MatchRoute,
            ResultsWinnerRoute,
        )
        composeTestRule.setContent {
            NavigationSampleApp(backStack = backStack)
        }

        composeTestRule.onNodeWithText("Leaderboards").performClick()

        assertThat(backStack.toList())
            .containsExactly(TitleRoute, LeaderboardRoute)
            .inOrder()
    }

    @Test
    fun losingFlow_popsInGameAndReturnsToMatch() {
        val backStack = NavBackStack<NavKey>(TitleRoute, RegisterRoute, MatchRoute, InGameRoute)
        composeTestRule.setContent {
            NavigationSampleApp(backStack = backStack)
        }

        composeTestRule.onNodeWithText("22").performClick()
        assertThat(backStack.toList())
            .containsExactly(TitleRoute, RegisterRoute, MatchRoute, GameOverRoute)
            .inOrder()

        composeTestRule.onNodeWithText("Try Again?").performClick()
        assertThat(backStack.toList())
            .containsExactly(TitleRoute, RegisterRoute, MatchRoute)
            .inOrder()
    }

    @Test
    fun deepLink_buildsSyntheticBackStackForUserProfile() {
        val httpsKeys = resolveInitialKeys("https://www.example.com/user/Flo")
        assertThat(httpsKeys)
            .containsExactly(TitleRoute, LeaderboardRoute, UserProfileRoute("Flo"))
            .inOrder()

        val httpKeys = resolveInitialKeys("http://www.example.com/user/Ly")
        assertThat(httpKeys)
            .containsExactly(TitleRoute, LeaderboardRoute, UserProfileRoute("Ly"))
            .inOrder()

        assertThat(resolveInitialKeys(null)).containsExactly(TitleRoute)
        assertThat(resolveInitialKeys("https://www.example.com/unknown"))
            .containsExactly(TitleRoute)

        val backStack = NavBackStack(*httpsKeys.toTypedArray())
        composeTestRule.setContent {
            NavigationSampleApp(backStack = backStack)
        }

        composeTestRule.onNodeWithText("Flo").assertIsDisplayed()
    }
}
