/*
 * Copyright 2018, The Android Open Source Project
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

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val InGameBackground = Color(0xFF7DFFFF)
private val QuestionTextColor = Color(0xFF212121)

private val answerResources = listOf(
    R.string.answer_1,
    R.string.answer_2,
    R.string.answer_3,
    R.string.answer_4,
)

/**
 * Shows a trivia question and four answers.
 */
@Composable
fun InGameScreen(
    onWin: () -> Unit,
    onGameOver: () -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(InGameBackground)
            .safeDrawingPadding(),
        verticalArrangement = Arrangement.Center,
    ) {
        Image(
            painter = painterResource(R.drawable.image_category_tvmovies_raster),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp)
                .height(225.dp),
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = stringResource(R.string.question_1),
            color = QuestionTextColor,
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            lineHeight = 36.sp,
            modifier = Modifier.padding(horizontal = 34.dp),
        )
        Spacer(modifier = Modifier.height(24.dp))
        answerResources.forEach { answerRes ->
            val onSelect = if (answerRes == R.string.answer_3) onWin else onGameOver
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 34.dp, vertical = 4.dp)
                    .clickable(onClick = onSelect),
            ) {
                Checkbox(
                    checked = false,
                    onCheckedChange = { onSelect() },
                )
                Text(
                    text = stringResource(answerRes),
                    color = QuestionTextColor,
                )
            }
        }
    }
}
