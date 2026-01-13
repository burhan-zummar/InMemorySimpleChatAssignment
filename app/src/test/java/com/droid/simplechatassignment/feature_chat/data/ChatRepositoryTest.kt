package com.droid.simplechatassignment.feature_chat.data

import com.droid.simplechatassignment.feature_chat.domain.ChatMessage
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class ChatRepositoryTest {

    private lateinit var repository: ChatRepository

    @Before
    fun setUp() {
        repository = ChatRepository()
    }

    @Test
    fun `first message should add match in result`() {
        val message = ChatMessage(text = "Hi", isUser = true)

        repository.addMessage(message)

        val result = repository.getMessages()
        assertEquals(1, result.size)
        assertEquals(message, result.first())
    }

    @Test
    fun `messages should be stored newest first`() {
        val first = ChatMessage("First", true)
        val second = ChatMessage("Second", true)

        repository.addMessage(first)
        repository.addMessage(second)

        val result = repository.getMessages()
        assertEquals(listOf(second, first), result)
    }
}