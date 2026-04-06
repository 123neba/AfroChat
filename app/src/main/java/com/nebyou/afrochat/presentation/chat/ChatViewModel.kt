package com.nebyou.afrochat.presentation.chat

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nebyou.afrochat.domain.models.Message
import com.nebyou.afrochat.domain.models.MessageStatus
import com.nebyou.afrochat.domain.usecases.chat.ObserveMessagesUseCase
import com.nebyou.afrochat.domain.usecases.chat.SendMessageUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.UUID
import javax.inject.Inject
import com.nebyou.afrochat.domain.repositories.IAuthRepository

@HiltViewModel
class ChatViewModel @Inject constructor(
    private val sendMessageUseCase: SendMessageUseCase,
    private val observeMessagesUseCase: ObserveMessagesUseCase,
    private val authRepository: IAuthRepository
) : ViewModel() {

    private val _messages = MutableStateFlow<List<Message>>(emptyList())
    val messages = _messages.asStateFlow()
    
    private val _currentUserId = MutableStateFlow("")
    val currentUserId = _currentUserId.asStateFlow()
    
    init {
        viewModelScope.launch {
            authRepository.getCurrentUser()?.let { user ->
                _currentUserId.value = user.username
            }
        }
    }

    fun loadMessages(chatId: String) {
        viewModelScope.launch {
            observeMessagesUseCase(chatId).collect { msgs ->
                _messages.value = msgs
            }
        }
    }

    fun sendMessage(chatId: String, text: String, sender: String, receiver: String) {
        val msg = Message(
            id = UUID.randomUUID().toString(),
            chatId = chatId,
            senderUsername = sender,
            receiverUsername = receiver,
            text = text,
            imageUrl = null,
            timestamp = System.currentTimeMillis(),
            status = MessageStatus.PENDING
        )
        viewModelScope.launch {
            sendMessageUseCase(msg)
        }
    }
}
