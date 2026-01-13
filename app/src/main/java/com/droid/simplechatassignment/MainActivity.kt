package com.droid.simplechatassignment

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.droid.simplechatassignment.feature_chat.data.ChatRepository
import com.droid.simplechatassignment.feature_chat.presentation.ChatScreen
import com.droid.simplechatassignment.feature_chat.presentation.ChatViewModel
import com.droid.simplechatassignment.ui.theme.SimpleChatAssignmentTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

            val viewModel = viewModel<ChatViewModel> {
                ChatViewModel(
                    repository = ChatRepository()
                )
            }
            SimpleChatAssignmentTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ChatScreen(
                        modifier = Modifier.padding(innerPadding),
                        viewModel = viewModel
                    )
                }
            }
        }
    }
}