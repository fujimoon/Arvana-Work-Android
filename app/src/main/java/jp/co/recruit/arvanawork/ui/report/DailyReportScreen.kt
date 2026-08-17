package jp.co.recruit.arvanawork.ui.report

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
import jp.co.recruit.arvanawork.data.model.DailyReport
import jp.co.recruit.arvanawork.ui.components.*
import jp.co.recruit.arvanawork.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DailyReportScreen() {
    val viewModel: ReportViewModel = hiltViewModel()
    val reports by viewModel.reports.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val submitSuccess by viewModel.submitSuccess.collectAsState()
    var showSheet by remember { mutableStateOf(false) }
    var recipientId by remember { mutableStateOf("") }
    var content by remember { mutableStateOf("") }
    var tasks by remember { mutableStateOf(listOf("")) }
    var challenges by remember { mutableStateOf("") }
    var nextPlan by remember { mutableStateOf("") }
    var workHours by remember { mutableStateOf(8f) }

    LaunchedEffect(submitSuccess) {
        if (submitSuccess) { showSheet = false; viewModel.resetSubmitSuccess() }
    }

    Column {
        ArvanaTopBar(title = "日報", actions = {
            IconButton(onClick = { showSheet = true }) {
                Icon(Icons.Default.Add, contentDescription = "作成", tint = Color.White)
            }
        })

        if (isLoading && reports.isEmpty()) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { CircularProgressIndicator(color = ArvanaBlue) }
        } else {
            LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                items(reports) { report -> ReportCard(report) }
            }
        }
    }

    if (showSheet) {
        ModalBottomSheet(onDismissRequest = { showSheet = false }) {
            Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text("日報作成", fontWeight = FontWeight.SemiBold, fontSize = 16.sp)
                OutlinedTextField(value = recipientId, onValueChange = { recipientId = it }, label = { Text("送信先ID") }, modifier = Modifier.fillMaxWidth(), singleLine = true)
                OutlinedTextField(value = content, onValueChange = { content = it }, label = { Text("業務内容") }, modifier = Modifier.fillMaxWidth().height(100.dp), maxLines = 5)
                Text("勤務時間: ${workHours.toInt()}時間", fontSize = 13.sp, color = ArvanaGray)
                Slider(value = workHours, onValueChange = { workHours = it }, valueRange = 0f..24f, steps = 47, colors = SliderDefaults.colors(thumbColor = ArvanaBlue, activeTrackColor = ArvanaBlue))
                ArvanaButton("日報を送信", onClick = { viewModel.submitReport(recipientId, java.time.LocalDate.now().toString(), content, tasks, challenges, nextPlan, workHours.toDouble()) }, modifier = Modifier.fillMaxWidth(), enabled = content.isNotEmpty() && recipientId.isNotEmpty(), isLoading = isLoading)
                Spacer(Modifier.height(20.dp))
            }
        }
    }
}

@Composable
fun ReportCard(report: DailyReport) {
    ArvanaCard {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Column {
                    Text(report.date.take(10), fontWeight = FontWeight.SemiBold, fontSize = 14.sp, color = ArvanaText)
                    report.author?.employeeProfile?.displayName?.let { Text(it, color = ArvanaGray, fontSize = 12.sp) }
                }
                Column(horizontalAlignment = Alignment.End, verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    StatusBadge(
                        report.statusDisplay,
                        if (report.status == "SUBMITTED") Color(0xFF2563EB) else Color(0xFF059669),
                        if (report.status == "SUBMITTED") Color(0xFFEFF6FF) else Color(0xFFECFDF5)
                    )
                    Text("${report.workHours.toInt()}時間", color = ArvanaGray, fontSize = 11.sp)
                }
            }
            Text(report.content, color = ArvanaText, fontSize = 13.sp, maxLines = 2, lineHeight = 20.sp)
            if (report.completedTasks.isNotEmpty()) {
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    report.completedTasks.take(3).forEach { task -> ArvanaTag(task) }
                }
            }
        }
    }
}
