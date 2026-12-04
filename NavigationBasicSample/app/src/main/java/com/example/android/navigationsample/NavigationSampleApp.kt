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

import androidx.activity.compose.LocalActivity
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.deeplink.DeepLinkRequest
import androidx.navigation3.runtime.deeplink.DeepLinkUri
import androidx.navigation3.runtime.deeplink.UriDeepLinkMatcher
import androidx.navigation3.runtime.deeplink.withBackStack
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.metadata
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import androidx.navigationevent.NavigationEvent
import kotlinx.serialization.serializer

private const val SLIDE_DURATION_MS = 700

private val userProfileDeepLinkMatcher by lazy {
    UriDeepLinkMatcher(
        uriPattern = DeepLinkUri("www.example.com/user/{userName}"),
        serializer = serializer<UserProfileRoute>(),
    ).withBackStack { matchResult ->
        listOf(TitleScreenRoute, matchResult.key)
    }
}

private fun resolveInitialBackStack(deepLinkUri: String?): List<NavKey> =
    deepLinkUri
        ?.let { uri -> userProfileDeepLinkMatcher.match(DeepLinkRequest(uri = DeepLinkUri(uri))) }
        ?.backStack
        ?: listOf(TitleScreenRoute)

/**
 * Root composable hosting the Navigation 3 back stack and screen transitions.
 */
@Composable
fun NavigationSampleApp() {
    val deepLinkUri = LocalActivity.current?.intent?.data?.toString()
    val initialKeys = remember(deepLinkUri) { resolveInitialBackStack(deepLinkUri) }
    val backStack: NavBackStack<NavKey> = rememberNavBackStack(*initialKeys.toTypedArray())

    MaterialTheme {
        NavDisplay(
            backStack = backStack,
            onBack = backStack::removeLastOrNull,
            transitionSpec = {
                slideInHorizontally(animationSpec = tween(SLIDE_DURATION_MS)) { it } togetherWith
                    slideOutHorizontally(animationSpec = tween(SLIDE_DURATION_MS)) { -it }
            },
            popTransitionSpec = {
                slideInHorizontally(animationSpec = tween(SLIDE_DURATION_MS)) { -it } togetherWith
                    slideOutHorizontally(animationSpec = tween(SLIDE_DURATION_MS)) { it }
            },
            predictivePopTransitionSpec = { swipeEdge ->
                if (swipeEdge == NavigationEvent.EDGE_RIGHT) {
                    slideInHorizontally { it } togetherWith slideOutHorizontally { -it }
                } else {
                    slideInHorizontally { -it } togetherWith slideOutHorizontally { it }
                }
            },
            entryProvider = entryProvider {
                entry<TitleScreenRoute> {
                    TitleScreen(
                        onPlayClick = { backStack.add(RegisterRoute) },
                        onLeaderboardClick = { backStack.add(LeaderboardRoute) },
                    )
                }
                entry<RegisterRoute> {
                    RegisterScreen(
                        onSignUpClick = { backStack.add(MatchRoute) },
                    )
                }
                entry<MatchRoute> {
                    MatchScreen(
                        onStartClick = { backStack.add(InGameRoute) },
                    )
                }
                entry<InGameRoute> {
                    InGameScreen(
                        onWin = {
                            backStack.popUpTo(MatchRoute)
                            backStack.add(ResultsWinnerRoute)
                        },
                        onGameOver = {
                            backStack.popUpTo(MatchRoute)
                            backStack.add(GameOverRoute)
                        },
                    )
                }
                entry<ResultsWinnerRoute>(
                    metadata = metadata {
                        put(NavDisplay.TransitionKey) {
                            fadeIn() togetherWith fadeOut()
                        }
                    },
                ) {
                    ResultsWinnerScreen(
                        onNextMatchClick = { backStack.popUpTo(MatchRoute) },
                        onLeaderboardClick = {
                            backStack.popUpTo(TitleScreenRoute)
                            backStack.add(LeaderboardRoute)
                        },
                    )
                }
                entry<GameOverRoute>(
                    metadata = metadata {
                        put(NavDisplay.TransitionKey) {
                            fadeIn() togetherWith fadeOut()
                        }
                    },
                ) {
                    GameOverScreen(
                        onTryAgainClick = { backStack.popUpTo(MatchRoute) },
                    )
                }
                entry<LeaderboardRoute> {
                    LeaderboardScreen(
                        onUserClick = { userName -> backStack.add(UserProfileRoute(userName)) },
                    )
                }
                entry<UserProfileRoute> { route ->
                    UserProfileScreen(userName = route.userName)
                }
            },
        )
    }
}

private fun MutableList<NavKey>.popUpTo(target: NavKey) {
    val targetIndex = lastIndexOf(target)
    if (targetIndex >= 0) {
        subList(targetIndex + 1, size).clear()
    }
}
