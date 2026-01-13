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
) : ViewModel() {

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
        // autoReplyJob?.cancel() // commented for link each user message with auto-reply message

        // Start new auto-reply
        // trigger automated reply after 5 seconds
        autoReplyJob = simulateReply(userObj = userMessage)
    }

    private fun simulateReply(userObj: ChatMessage): Job {
        return viewModelScope.launch {
            delay(5000L) // 5 seconds delay

            val reply = ChatMessage(
                text = "Auto-reply ${userObj.text}",
                isUser = false,
                id = userObj.id // assign the user id to the reply message
            )
            repository.addMessage(reply)
            _messages.value = repository.getMessages()
        }
    }

    // function created to test the delete functionality
    // deletes sender + associated auto-reply
    // not used in the app
    // used for test case
    fun deleteMessages(id: String) {
        repository.deleteMessages(id)
        _messages.value = repository.getMessages()
    }
}