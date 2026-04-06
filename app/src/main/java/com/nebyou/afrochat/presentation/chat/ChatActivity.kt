package com.nebyou.afrochat.presentation.chat

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.nebyou.afrochat.domain.models.Message
import com.nebyou.afrochat.presentation.chat.components.MessageBubble
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class ChatActivity : ComponentActivity() {

    private val viewModel: ChatViewModel by viewModels()

    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        val chatId = intent.getStringExtra("CHAT_ID") ?: return finish()
        val receiverName = intent.getStringExtra("RECEIVER_NAME") ?: "Chat"
        val receiverId = intent.getStringExtra("RECEIVER_ID") ?: ""

        viewModel.loadMessages(chatId)

        setContent {
            MaterialTheme(colorScheme = darkColorScheme()) { // Dark Mode Priority per specs
                val messages by viewModel.messages.collectAsState()
                val currentUserId by viewModel.currentUserId.collectAsState()
                
                Scaffold(
                    topBar = {
                        TopAppBar(
                            title = { Text(receiverName) }
                        )
                    },
                    bottomBar = {
                        MessageInput { text -> 
                            if (currentUserId.isNotEmpty()) {
                                viewModel.sendMessage(chatId, text, currentUserId, receiverId)
                            }
                        }
                    }
                ) { innerPadding ->
                    MessageAdapter(
                        modifier = Modifier.padding(innerPadding),
                        messages = messages,
                        currentUserId = currentUserId
                    )
                }
            }
        }
    }
}

@Composable
fun MessageAdapter(
    modifier: Modifier = Modifier,
    messages: List<Message>,
    currentUserId: String
) {
    val listState = rememberLazyListState()
    val coroutineScope = rememberCoroutineScope()

    LaunchedEffect(messages.size) {
        if (messages.isNotEmpty()) {
            coroutineScope.launch { listState.animateScrollToItem(messages.size - 1) }
        }
    }

    LazyColumn(
        state = listState,
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 8.dp),
        contentPadding = PaddingValues(vertical = 8.dp)
    ) {
        items(messages) { msg ->
            MessageBubble(
                message = msg,
                isSender = msg.senderUsername == currentUserId
            )
            Spacer(modifier = Modifier.height(4.dp))
        }
    }
}

@Composable
fun MessageInput(onSendClick: (String) -> Unit) {
    var text by remember { mutableStateOf("") }

    Surface(
        color = MaterialTheme.colorScheme.surfaceVariant,
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .padding(8.dp)
                .fillMaxWidth(),
            verticalAlignment = androidx.compose.ui.Alignment.CenterVertically
        ) {
            OutlinedTextField(
                value = text,
                onValueChange = { text = it },
                modifier = Modifier.weight(1f),
                placeholder = { Text("Type a message") },
                maxLines = 4
            )
            IconButton(
                onClick = { 
                    if (text.isNotBlank()) {
                        onSendClick(text)
                        text = ""
                    }
                }
            ) {
                Icon(Icons.AutoMirrored.Filled.Send, contentDescription = "Send")
            }
        }
    }
}
