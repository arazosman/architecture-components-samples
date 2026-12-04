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

import androidx.activity.ComponentActivity
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.v2.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class NavigationFlowTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<ComponentActivity>()

    @Test
    fun winFlow_backFromResultsSkipsInGameAndReturnsToMatch() {
        composeTestRule.setContent { NavigationSampleApp() }

        composeTestRule.onNodeWithText("Play").performClick()
        composeTestRule.onNodeWithText("sign up").performScrollTo().performClick()
        composeTestRule.onNodeWithText("Start").performClick()
        composeTestRule.onNodeWithText("42").performClick()
        composeTestRule.onNodeWithText("Congratulations!").assertIsDisplayed()

        composeTestRule.activityRule.scenario.onActivity {
            it.onBackPressedDispatcher.onBackPressed()
        }
        composeTestRule.onNodeWithText("VS").assertIsDisplayed()
    }

    @Test
    fun winFlow_leaderboardPopsToTitleScreen() {
        composeTestRule.setContent { NavigationSampleApp() }

        composeTestRule.onNodeWithText("Play").performClick()
        composeTestRule.onNodeWithText("sign up").performScrollTo().performClick()
        composeTestRule.onNodeWithText("Start").performClick()
        composeTestRule.onNodeWithText("42").performClick()
        composeTestRule.onNodeWithText("Leaderboards").performClick()
        composeTestRule.onNodeWithText("Flo").assertIsDisplayed()

        composeTestRule.activityRule.scenario.onActivity {
            it.onBackPressedDispatcher.onBackPressed()
        }
        composeTestRule.onNodeWithText("Trivia!").assertIsDisplayed()
    }

    @Test
    fun gameOverFlow_tryAgainReturnsToMatch() {
        composeTestRule.setContent { NavigationSampleApp() }

        composeTestRule.onNodeWithText("Play").performClick()
        composeTestRule.onNodeWithText("sign up").performScrollTo().performClick()
        composeTestRule.onNodeWithText("Start").performClick()
        composeTestRule.onNodeWithText("22").performClick()
        composeTestRule.onNodeWithText("Game Over").assertIsDisplayed()

        composeTestRule.onNodeWithText("Try Again?").performClick()
        composeTestRule.onNodeWithText("VS").assertIsDisplayed()
    }

    @Test
    fun leaderboard_clickingUserDisplaysProfile() {
        composeTestRule.setContent { NavigationSampleApp() }

        composeTestRule.onNodeWithText("Leaderboards").performClick()
        composeTestRule.onNodeWithText("Flo").performClick()

        composeTestRule.onNodeWithText("Flo").assertIsDisplayed()
        composeTestRule.onNodeWithText("Rank").assertIsDisplayed()
    }
}
