package jp.co.recruit.arvanawork.ui.memo

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import jp.co.recruit.arvanawork.data.model.WorkMemo
import jp.co.recruit.arvanawork.ui.components.*
import jp.co.recruit.arvanawork.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WorkMemoScreen(userRole: String = "") {
    val viewModel: MemoViewModel = hiltViewModel()
    val memos by viewModel.memos.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val error by viewModel.error.collectAsState()
    var showSheet by remember { mutableStateOf(false) }
    var newContent by remember { mutableStateOf("") }
    var newTags by remember { mutableStateOf("") }

    val isEmployer = userRole == "EMPLOYER"

    Column {
        ArvanaTopBar(
            title = if (isEmployer) "従業員業務メモ" else "業務メモ",
            actions = {
                if (!isEmployer) {
                    IconButton(onClick = { showSheet = true }) {
                        Icon(Icons.Default.Add, contentDescription = "追加", tint = Color.White)
                    }
                }
            }
        )

        if (error != null) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(error ?: "", color = androidx.compose.ui.graphics.Color.Red, fontSize = 14.sp)
                    Spacer(Modifier.height(12.dp))
                    ArvanaButton("再読み込み", onClick = { viewModel.loadMemos() }, modifier = Modifier.padding(horizontal = 32.dp))
                }
            }
        } else if (isLoading && memos.isEmpty()) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { CircularProgressIndicator(color = ArvanaBlue) }
        } else {
            LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                items(memos) { memo ->
                    if (isEmployer) {
                        EmployerMemoCard(memo = memo)
                    } else {
                        MemoCard(memo = memo, onDelete = { viewModel.deleteMemo(memo.id) })
                    }
                }
                if (memos.isEmpty()) {
                    item {
                        Box(modifier = Modifier.fillParentMaxSize(), contentAlignment = Alignment.Center) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Icon(Icons.Default.Note, contentDescription = null, tint = Color.LightGray, modifier = Modifier.size(64.dp))
                                Spacer(Modifier.height(12.dp))
                                Text(
                                    if (isEmployer) "従業員の業務メモはまだありません" else "メモはまだありません",
                                    color = ArvanaGray
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    if (!isEmployer && showSheet) {
        ModalBottomSheet(onDismissRequest = { showSheet = false }) {
            Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text("新しいメモ", fontWeight = FontWeight.SemiBold, fontSize = 16.sp)
                OutlinedTextField(value = newContent, onValueChange = { newContent = it }, label = { Text("メモ内容") }, modifier = Modifier.fillMaxWidth().height(120.dp), maxLines = 5)
                OutlinedTextField(value = newTags, onValueChange = { newTags = it }, label = { Text("タグ（カンマ区切り）") }, modifier = Modifier.fillMaxWidth(), singleLine = true)
                ArvanaButton("追加する", onClick = {
                    val tags = newTags.split(",").map { it.trim() }.filter { it.isNotEmpty() }
                    viewModel.createMemo(newContent, tags)
                    newContent = ""; newTags = ""; showSheet = false
                }, modifier = Modifier.fillMaxWidth(), enabled = newContent.isNotEmpty())
                Spacer(Modifier.height(20.dp))
            }
        }
    }
}

@Composable
fun EmployerMemoCard(memo: WorkMemo) {
    val authorName = memo.user?.employeeProfile?.displayName ?: memo.user?.email ?: "不明"
    ArvanaCard {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(authorName, color = ArvanaBlue, fontSize = 12.sp, fontWeight = FontWeight.Medium)
                if (memo.pinned) {
                    Icon(Icons.Default.PushPin, contentDescription = null, tint = ArvanaBlue, modifier = Modifier.size(14.dp))
                }
            }
            Text(memo.content, color = ArvanaText, fontSize = 14.sp, lineHeight = 20.sp, maxLines = 5)
            if (memo.tags.isNotEmpty()) {
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    memo.tags.forEach { tag -> ArvanaTag("#$tag") }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MemoCard(memo: WorkMemo, onDelete: () -> Unit) {
    val dismissState = rememberSwipeToDismissBoxState(
        confirmValueChange = { if (it == SwipeToDismissBoxValue.EndToStart) { onDelete(); true } else false }
    )
    SwipeToDismissBox(state = dismissState, backgroundContent = {
        Box(modifier = Modifier.fillMaxSize().padding(end = 20.dp), contentAlignment = Alignment.CenterEnd) {
            Icon(Icons.Default.Delete, contentDescription = "削除", tint = Color.Red)
        }
    }) {
        ArvanaCard {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                if (memo.pinned) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                        Icon(Icons.Default.PushPin, contentDescription = null, tint = ArvanaBlue, modifier = Modifier.size(14.dp))
                        Text("ピン留め", color = ArvanaBlue, fontSize = 11.sp, fontWeight = FontWeight.Medium)
                    }
                }
                Text(memo.content, color = ArvanaText, fontSize = 14.sp, lineHeight = 20.sp, maxLines = 5)
                if (memo.tags.isNotEmpty()) {
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        memo.tags.forEach { tag -> ArvanaTag("#$tag") }
                    }
                }
            }
        }
    }
}
