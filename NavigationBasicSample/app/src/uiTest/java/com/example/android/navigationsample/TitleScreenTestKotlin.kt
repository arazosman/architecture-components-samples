/*
 * Copyright 2019, The Android Open Source Project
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

/**
 * Navigation tests for the title screen that run both on device/emulator and on the JVM with
 * Robolectric.
 */
@RunWith(AndroidJUnit4::class)
class TitleScreenTestKotlin {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun testNavigateToPlay() {
        val backStack = NavBackStack<NavKey>(TitleRoute)
        composeTestRule.setContent {
            NavigationSampleApp(backStack = backStack)
        }

        composeTestRule.onNodeWithText("Play").performClick()

        assertThat(backStack.toList()).containsExactly(TitleRoute, RegisterRoute).inOrder()
    }

    @Test
    fun testNavigateToLeaderboard() {
        val backStack = NavBackStack<NavKey>(TitleRoute)
        composeTestRule.setContent {
            NavigationSampleApp(backStack = backStack)
        }

        composeTestRule.onNodeWithText("Leaderboards").performClick()

        assertThat(backStack.toList()).containsExactly(TitleRoute, LeaderboardRoute).inOrder()
    }
}
