package com.droid.simplechatassignment.feature_chat.domain

/**
 * Represents a chat message.
 * isUser = true → right aligned
 * isUser = false → left aligned
 */
data class ChatMessage(
    val text: String,
    val isUser: Boolean,
    val timestamp: Long = System.currentTimeMillis()
)
