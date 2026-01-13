package com.droid.simplechatassignment.feature_chat.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.droid.simplechatassignment.feature_chat.domain.ChatMessage
import com.droid.simplechatassignment.ui.theme.Purple80
import com.droid.simplechatassignment.ui.theme.PurpleGrey80

/**
 * Represents a chat bubble.
 */
@Composable
fun ChatMessageItem(
    message: ChatMessage
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = if (message.isUser)
            Arrangement.End else Arrangement.Start
    ) {
        Box(
            modifier = Modifier
                .padding(8.dp)
                .background(
                    color = if (message.isUser) Purple80 else PurpleGrey80,
                    shape = RoundedCornerShape(10.dp)
                )
                .padding(start = 12.dp, top = 8.dp, end = 12.dp, bottom = 8.dp)
        ) {
            Text(
                text = message.text,
                fontSize = 16.sp
            )
        }
    }
}