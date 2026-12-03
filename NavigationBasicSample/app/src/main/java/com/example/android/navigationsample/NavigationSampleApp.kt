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

import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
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
import kotlinx.serialization.Serializable
import kotlinx.serialization.serializer

@Serializable
data object TitleRoute : NavKey

@Serializable
data object RegisterRoute : NavKey

@Serializable
data object LeaderboardRoute : NavKey

@Serializable
data object MatchRoute : NavKey

@Serializable
data object InGameRoute : NavKey

@Serializable
data object ResultsWinnerRoute : NavKey

@Serializable
data object GameOverRoute : NavKey

@Serializable
data class UserProfileRoute(val userName: String = "Ali Connors") : NavKey

private val userProfileDeepLinkMatchers = listOf("https", "http").map { scheme ->
    UriDeepLinkMatcher(
        uriPattern = DeepLinkUri("$scheme://www.example.com/user/{userName}"),
        serializer = serializer<UserProfileRoute>(),
    ).withBackStack { matchResult ->
        listOf(TitleRoute, LeaderboardRoute, matchResult.key)
    }
}

fun resolveInitialKeys(uri: String?): List<NavKey> {
    if (uri == null) return listOf(TitleRoute)
    val request = DeepLinkRequest(uri = DeepLinkUri(uri))
    return userProfileDeepLinkMatchers
        .firstNotNullOfOrNull { matcher -> matcher.match(request) }
        ?.backStack
        ?: listOf(TitleRoute)
}

@Composable
fun NavigationSampleApp(initialKeys: List<NavKey>) {
    NavigationSampleApp(backStack = rememberNavBackStack(*initialKeys.toTypedArray()))
}

@Composable
fun NavigationSampleApp(backStack: NavBackStack<NavKey>) {
    MaterialTheme {
        NavDisplay(
            backStack = backStack,
            onBack = { backStack.removeLastOrNull() },
            transitionSpec = {
                slideInHorizontally { it } togetherWith slideOutHorizontally { -it }
            },
            popTransitionSpec = {
                slideInHorizontally { -it } togetherWith slideOutHorizontally { it }
            },
            predictivePopTransitionSpec = { swipeEdge ->
                if (swipeEdge == NavigationEvent.EDGE_RIGHT) {
                    slideInHorizontally { it } togetherWith slideOutHorizontally { -it }
                } else {
                    slideInHorizontally { -it } togetherWith slideOutHorizontally { it }
                }
            },
            entryProvider = entryProvider {
                entry<TitleRoute> {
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
                entry<LeaderboardRoute> {
                    LeaderboardScreen(
                        onUserClick = { userName -> backStack.add(UserProfileRoute(userName)) },
                    )
                }
                entry<MatchRoute> {
                    MatchScreen(
                        onStartClick = { backStack.add(InGameRoute) },
                    )
                }
                entry<InGameRoute> {
                    InGameScreen(
                        onCorrectAnswerClick = {
                            backStack.popUpTo(MatchRoute, inclusive = false)
                            backStack.add(ResultsWinnerRoute)
                        },
                        onWrongAnswerClick = {
                            backStack.popUpTo(MatchRoute, inclusive = false)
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
                        onNextMatchClick = { backStack.popUpTo(MatchRoute, inclusive = false) },
                        onLeaderboardClick = {
                            backStack.popUpTo(TitleRoute, inclusive = false)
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
                        onTryAgainClick = { backStack.popUpTo(MatchRoute, inclusive = false) },
                    )
                }
                entry<UserProfileRoute> { route ->
                    UserProfileScreen(userName = route.userName)
                }
            },
        )
    }
}

private fun MutableList<NavKey>.popUpTo(target: NavKey, inclusive: Boolean) {
    val targetIndex = lastIndexOf(target)
    if (targetIndex >= 0) {
        val fromIndex = if (inclusive) targetIndex else targetIndex + 1
        subList(fromIndex, size).clear()
    }
}
