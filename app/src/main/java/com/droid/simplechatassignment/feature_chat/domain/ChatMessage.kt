package com.droid.simplechatassignment.feature_chat.domain

import java.util.UUID

/**
 * Represents a chat message.
 * isUser = true → right aligned
 * isUser = false → left aligned
 */
data class ChatMessage(
    val text: String,
    val isUser: Boolean,
    val timestamp: Long = System.currentTimeMillis(),
    // identifier for the simulated reply
    var id: String = UUID.randomUUID().toString()
)
