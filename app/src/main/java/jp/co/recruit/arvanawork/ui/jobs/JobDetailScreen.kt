package jp.co.recruit.arvanawork.ui.jobs

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import jp.co.recruit.arvanawork.ui.components.*
import jp.co.recruit.arvanawork.ui.theme.*

@Composable
fun JobDetailScreen(jobId: String) {
    val viewModel: JobsViewModel = hiltViewModel()
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(jobId) { viewModel.loadJobDetail(jobId) }

    val job = uiState.selectedJob
    val applied = jobId in uiState.appliedJobIds

    Column {
        ArvanaTopBar(title = job?.title ?: "求人詳細")
        if (job == null) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = ArvanaBlue)
            }
        } else {
            Column(modifier = Modifier.verticalScroll(rememberScrollState()).padding(20.dp), verticalArrangement = Arrangement.spacedBy(20.dp)) {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(job.title, fontWeight = FontWeight.SemiBold, fontSize = 22.sp, color = ArvanaText)
                    Text(job.employerProfile?.companyName ?: "", color = ArvanaGray, fontSize = 15.sp)
                    job.employerProfile?.industry?.let { Text(it, color = ArvanaAccent, fontSize = 13.sp) }
                }

                Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    Text(job.jobType, color = ArvanaGray, fontSize = 13.sp)
                    job.location?.let { Text(it, color = ArvanaGray, fontSize = 13.sp) }
                }
                job.salaryRange?.let { Text(it, color = ArvanaBlue, fontSize = 16.sp, fontWeight = FontWeight.SemiBold) }

                Divider()

                if (job.description.isNotEmpty()) {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("求人内容", fontWeight = FontWeight.SemiBold, fontSize = 14.sp, color = ArvanaText)
                        Text(job.description, fontSize = 14.sp, color = ArvanaText, lineHeight = 22.sp)
                    }
                }

                if (job.requiredSkills.isNotEmpty()) {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("求めるスキル", fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            job.requiredSkills.take(6).forEach { ArvanaTag(it) }
                        }
                    }
                }

                if (job.benefits.isNotEmpty()) {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("福利厚生", fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            job.benefits.take(4).forEach { ArvanaTag(it, color = Color(0xFF059669), backgroundColor = Color(0xFFECFDF5)) }
                        }
                    }
                }

                Divider()

                if (applied) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Icon(Icons.Default.CheckCircle, contentDescription = null, tint = Color(0xFF059669))
                        Text("応募済み", color = Color(0xFF059669), fontWeight = FontWeight.SemiBold)
                    }
                } else {
                    ArvanaButton("この求人に応募する", onClick = { viewModel.applyJob(jobId) }, modifier = Modifier.fillMaxWidth())
                }
            }
        }
    }
}
