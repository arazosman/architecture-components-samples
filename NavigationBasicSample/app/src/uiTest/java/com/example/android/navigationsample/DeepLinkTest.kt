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

import android.content.Intent
import android.net.Uri
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.v2.createEmptyComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.test.core.app.ActivityScenario
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class DeepLinkTest {

    @get:Rule
    val composeTestRule = createEmptyComposeRule()

    @Test
    fun httpsDeepLink_opensUserProfileAndBackReturnsToTitle() {
        val intent = Intent(
            Intent.ACTION_VIEW,
            Uri.parse("https://www.example.com/user/Flo"),
            ApplicationProvider.getApplicationContext(),
            MainActivity::class.java,
        )

        ActivityScenario.launch<MainActivity>(intent).use { scenario ->
            composeTestRule.onNodeWithText("Flo").assertIsDisplayed()

            scenario.onActivity { it.onBackPressedDispatcher.onBackPressed() }
            composeTestRule.onNodeWithText("Trivia!").assertIsDisplayed()
        }
    }

    @Test
    fun httpDeepLink_opensUserProfile() {
        val intent = Intent(
            Intent.ACTION_VIEW,
            Uri.parse("http://www.example.com/user/Ly"),
            ApplicationProvider.getApplicationContext(),
            MainActivity::class.java,
        )

        ActivityScenario.launch<MainActivity>(intent).use {
            composeTestRule.onNodeWithText("Ly").assertIsDisplayed()
        }
    }
}
