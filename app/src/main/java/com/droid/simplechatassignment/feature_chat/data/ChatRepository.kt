package com.droid.simplechatassignment.feature_chat.data

import com.droid.simplechatassignment.feature_chat.domain.ChatMessage

/**
 * Represents a chat repository.
 * messages -> In-memory list
 * add new message on top in the list
 */
class ChatRepository {

    private val messages = mutableListOf<ChatMessage>()

    fun addMessage(message: ChatMessage) {
        messages.add(0, message)
    }

    fun getMessages(): List<ChatMessage> = messages.toList()

    // deletes both messages, user and reply, associated with the id
    fun deleteMessages(id: String) {
        messages.removeAll {
            it.id == id
        }
    }
}