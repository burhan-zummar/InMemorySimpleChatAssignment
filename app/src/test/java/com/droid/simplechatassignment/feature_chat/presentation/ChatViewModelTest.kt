package com.droid.simplechatassignment.feature_chat.presentation

import com.droid.simplechatassignment.feature_chat.data.ChatRepository
import com.droid.simplechatassignment.util.MainDispatcherRule
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.advanceTimeBy
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test

class ChatViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private lateinit var repository: ChatRepository
    private lateinit var viewModel: ChatViewModel

    @Before
    fun setUp() {
        repository = ChatRepository()
        viewModel = ChatViewModel(repository)
    }

    @Test
    fun `empty message should not be sent`() = runTest {
        viewModel.sendMessage("   ")

        assertTrue(viewModel.messages.value.isEmpty())
    }

    @Test
    fun `first message should be user message`() = runTest {
        val userMessage = "Hi"
        viewModel.sendMessage(userMessage)

        val messages = viewModel.messages.value
        assertEquals(1, messages.size)
        assertTrue(messages.first().isUser)
        assertEquals(userMessage, messages.first().text)
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    @Test
    fun `auto reply should be sent after 5 seconds`() = runTest {
        viewModel.sendMessage("Hi")

        // Wait for the auto response
        advanceTimeBy(5001L)

        val messages = viewModel.messages.value
        assertEquals(2, messages.size)

         val reply = messages.first()
         assertFalse(reply.isUser)
         assertEquals("This is an automated reply", reply.text)
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    @Test
    fun `newest first on multiple messages send`() = runTest {
        val firstMessage = "First"
        val secondMessage = "Second"
        val autoReply = "This is an automated reply"

        viewModel.sendMessage(firstMessage)
        advanceTimeBy(5001L)

        viewModel.sendMessage(secondMessage)
        advanceTimeBy(5001L)

        val messages = viewModel.messages.value

        // Expecting 4 messages: User(1), AutoReply(1), User(2), AutoReply(2)
        assertEquals(4, messages.size)
        assertEquals(autoReply, messages[0].text)
        assertEquals(secondMessage, messages[1].text)
        assertEquals(autoReply, messages[2].text)
        assertEquals(firstMessage, messages[3].text)
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    @Test
    fun `auto reply should be cancelled if new message sent within 5 seconds`() = runTest {
        viewModel.sendMessage("Hi")

        advanceTimeBy(3000L)

        viewModel.sendMessage("Hello again")

        advanceTimeBy(5001L)

        val messages = viewModel.messages.value

        // Only ONE auto reply should exist
        val autoReplies = messages.filter { !it.isUser }
        assertEquals(1, autoReplies.size)
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    @Test
    fun `delete message should remove both user and auto reply`() = runTest {
        viewModel.sendMessage("U1")
        viewModel.sendMessage("U2")

        advanceTimeBy(5001L)

        val messages = viewModel.messages.value
        assertEquals(4, messages.size)

        val reply = messages.first()
        viewModel.deleteMessages(reply.id) // deletes both user and auto reply

        advanceTimeBy(1L)

        // List should be updated with 2 messages
        val updatedMessages = viewModel.messages.value
        assertEquals(2, updatedMessages.size)
    }
}