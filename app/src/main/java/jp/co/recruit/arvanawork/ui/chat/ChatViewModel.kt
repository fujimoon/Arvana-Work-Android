package jp.co.recruit.arvanawork.ui.chat

import android.content.Context
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import jp.co.recruit.arvanawork.data.api.dataStore
import jp.co.recruit.arvanawork.data.model.*
import jp.co.recruit.arvanawork.data.repository.ChatRepository
import jp.co.recruit.arvanawork.data.socket.SocketManager
import jp.co.recruit.arvanawork.util.Constants
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ChatViewModel @Inject constructor(
    private val chatRepository: ChatRepository,
    private val socketManager: SocketManager,
    @ApplicationContext private val context: Context
) : ViewModel() {
    private val _chats = MutableStateFlow<List<Chat>>(emptyList())
    val chats: StateFlow<List<Chat>> = _chats.asStateFlow()

    private val _messages = MutableStateFlow<List<Message>>(emptyList())
    val messages: StateFlow<List<Message>> = _messages.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    private val _currentUserId = MutableStateFlow("")
    val currentUserId: StateFlow<String> = _currentUserId.asStateFlow()

    init {
        viewModelScope.launch {
            val uid = context.dataStore.data.first()[stringPreferencesKey(Constants.Prefs.USER_ID)]
            _currentUserId.value = uid ?: ""
        }
    }

    fun loadChats() {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            chatRepository.getChats()
                .onSuccess { _chats.value = it }
                .onFailure { _error.value = it.message }
            _isLoading.value = false
        }
    }

    fun loadMessages(chatId: String) {
        viewModelScope.launch {
            chatRepository.getMessages(chatId)
                .onSuccess { _messages.value = it }
                .onFailure { _error.value = it.message }
        }
    }

    fun connectSocket(chatId: String) {
        socketManager.connect(chatId)
        viewModelScope.launch {
            socketManager.newMessageFlow.collect { message ->
                if (_messages.value.none { it.id == message.id }) {
                    _messages.value = _messages.value + message
                }
            }
        }
    }

    fun sendMessage(chatId: String, content: String) {
        viewModelScope.launch {
            chatRepository.sendMessage(chatId, content)
                .onSuccess { message ->
                    if (_messages.value.none { it.id == message.id }) {
                        _messages.value = _messages.value + message
                    }
                }
                .onFailure { _error.value = it.message }
        }
    }

    override fun onCleared() {
        super.onCleared()
        socketManager.disconnect()
    }
}
