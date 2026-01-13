package com.droid.simplechatassignment.feature_chat.presentation

import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import com.droid.simplechatassignment.feature_chat.domain.ChatMessage
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import kotlinx.coroutines.flow.MutableStateFlow
import org.junit.Rule
import org.junit.Test

class ChatScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    private val messagesFlow = MutableStateFlow<List<ChatMessage>>(emptyList())

    // Mock the ViewModel
    private val viewModel = mockk<ChatViewModel>(relaxed = true) {
        every { messages } returns messagesFlow
    }

    @Test
    fun sendButton_initiallyDisabled_enabledWhenTextEntered() {
        composeTestRule.setContent {
            ChatScreen(viewModel = viewModel)
        }

        // Verify button is disabled initially
        composeTestRule.onNodeWithText("Send").assertIsNotEnabled()

        composeTestRule.onNodeWithText("Type a message").performTextInput("Hi")

        // Verify button is now enabled
        composeTestRule.onNodeWithText("Send").assertIsEnabled()
    }

    @Test
    fun clickingSend_callsViewModelSendMessage_andClearsInput() {
        composeTestRule.setContent {
            ChatScreen(viewModel = viewModel)
        }

        val userMessage = "Hi"

        composeTestRule.onNodeWithText("Type a message").performTextInput(userMessage)

        // Click Send
        composeTestRule.onNodeWithText("Send").performClick()

        // Verify ViewModel received the exact call
        verify { viewModel.sendMessage(userMessage) }

        // Verify text field is cleared after sending
        composeTestRule.onNodeWithText(userMessage).assertDoesNotExist()
        composeTestRule.onNodeWithText("Type a message").assertExists()
        composeTestRule.onNodeWithText("Send").assertIsNotEnabled()
    }
}