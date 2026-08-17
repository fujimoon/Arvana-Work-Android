package jp.co.recruit.arvanawork.ui.chat

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import jp.co.recruit.arvanawork.data.model.Chat
import jp.co.recruit.arvanawork.ui.components.ArvanaTopBar
import jp.co.recruit.arvanawork.ui.theme.*

@Composable
fun ChatListScreen(onChatClick: (String) -> Unit) {
    val viewModel: ChatViewModel = hiltViewModel()
    val chats by viewModel.chats.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val error by viewModel.error.collectAsState()

    LaunchedEffect(Unit) { viewModel.loadChats() }

    Column {
        ArvanaTopBar(title = "チャット")
        if (isLoading) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { CircularProgressIndicator(color = ArvanaBlue) }
        } else if (error != null) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(error ?: "エラーが発生しました", color = ArvanaGray, fontSize = 14.sp)
            }
        } else if (chats.isEmpty()) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("チャットはまだありません", color = ArvanaGray, fontSize = 14.sp)
            }
        } else {
            LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                items(chats) { chat ->
                    ChatRow(chat = chat, onClick = { onChatClick(chat.id) })
                }
            }
        }
    }
}

@Composable
fun ChatRow(chat: Chat, onClick: () -> Unit) {
    Card(
        onClick = onClick,
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Row(modifier = Modifier.padding(16.dp).fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier.size(48.dp),
                contentAlignment = Alignment.Center
            ) {
                Surface(
                    shape = CircleShape,
                    color = ArvanaBlue,
                    modifier = Modifier.fillMaxSize()
                ) {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            chat.displayName.firstOrNull()?.toString() ?: "?",
                            color = Color.White, fontWeight = FontWeight.SemiBold, fontSize = 18.sp
                        )
                    }
                }
            }
            Spacer(Modifier.width(12.dp))
            Column {
                Text(chat.displayName, fontWeight = FontWeight.SemiBold, fontSize = 15.sp, color = ArvanaText)
                chat.lastMessage?.let { Text(it.content, color = ArvanaGray, fontSize = 13.sp, maxLines = 1) }
            }
        }
    }
}
