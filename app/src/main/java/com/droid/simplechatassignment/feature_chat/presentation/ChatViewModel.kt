package com.droid.simplechatassignment.feature_chat.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.droid.simplechatassignment.feature_chat.data.ChatRepository
import com.droid.simplechatassignment.feature_chat.domain.ChatMessage
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * Represents a chat view model.
 */
class ChatViewModel(
    private val repository: ChatRepository
): ViewModel() {

    private val _messages = MutableStateFlow<List<ChatMessage>>(emptyList())
    val messages = _messages.asStateFlow()

    // Job reference and cancel it before starting a new one
    private var autoReplyJob: Job? = null

    fun sendMessage(text: String) {
        if (text.isBlank()) return

        val userMessage = ChatMessage(
            text = text,
            isUser = true
        )
        repository.addMessage(userMessage)
        _messages.value = repository.getMessages()

        // Cancel previous auto-reply
        autoReplyJob?.cancel()

        // Start new auto-reply
        // trigger automated reply after 5 seconds
        autoReplyJob = simulateReply()
    }

    private fun simulateReply(): Job {
        return viewModelScope.launch {
            delay(5000L) // 5 seconds delay

            val reply = ChatMessage(
                text = "This is an automated reply",
                isUser = false
            )
            repository.addMessage(reply)
            _messages.value = repository.getMessages()
        }
    }
}