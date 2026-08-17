package jp.co.recruit.arvanawork.ui.jobs

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import jp.co.recruit.arvanawork.data.model.Job
import jp.co.recruit.arvanawork.ui.components.*
import jp.co.recruit.arvanawork.ui.theme.*

@Composable
fun JobListScreen(onJobClick: (String) -> Unit, onSearchClick: () -> Unit) {
    val viewModel: JobsViewModel = hiltViewModel()
    val uiState by viewModel.uiState.collectAsState()

    Column {
        ArvanaTopBar(
            title = "求人一覧",
            actions = {
                IconButton(onClick = onSearchClick) {
                    Icon(Icons.Default.Search, contentDescription = "検索", tint = Color.White)
                }
            }
        )

        if (uiState.isLoading && uiState.jobs.isEmpty()) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = ArvanaBlue)
            }
        } else {
            LazyColumn(
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                if (uiState.matchingJobs.isNotEmpty()) {
                    item {
                        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(bottom = 4.dp)) {
                            Icon(Icons.Default.TrendingUp, contentDescription = null, tint = ArvanaBlue, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(6.dp))
                            Text("AIマッチング求人", fontWeight = FontWeight.SemiBold, color = ArvanaBlue, fontSize = 14.sp)
                        }
                    }
                    items(uiState.matchingJobs.take(3)) { job ->
                        JobCard(job = job, isMatching = true, onClick = { onJobClick(job.id) })
                    }
                    item { Spacer(Modifier.height(8.dp)) }
                }
                item {
                    Text("すべての求人 (${uiState.jobs.size})", color = ArvanaGray, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
                }
                items(uiState.jobs) { job ->
                    JobCard(job = job, isMatching = false, onClick = { onJobClick(job.id) })
                }
            }
        }
    }
}

@Composable
fun JobCard(job: Job, isMatching: Boolean, onClick: () -> Unit) {
    ArvanaCard(modifier = Modifier.fillMaxWidth()) {
        Surface(onClick = onClick, color = Color.Transparent) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(job.title, fontWeight = FontWeight.SemiBold, fontSize = 15.sp, color = ArvanaText)
                        Text(job.employerProfile?.companyName ?: "", color = ArvanaGray, fontSize = 13.sp)
                    }
                    if (isMatching && job.matchScore != null) {
                        Column(horizontalAlignment = Alignment.End) {
                            Icon(Icons.Default.TrendingUp, contentDescription = null, tint = Color(0xFF059669), modifier = Modifier.size(14.dp))
                            Text("${job.matchScore}%", color = Color(0xFF059669), fontSize = 13.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }

                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text(job.jobType, color = ArvanaGray, fontSize = 11.sp)
                    job.location?.let { Text(it, color = ArvanaGray, fontSize = 11.sp) }
                    job.salaryRange?.let { Text(it, color = ArvanaBlue, fontSize = 11.sp, fontWeight = FontWeight.Medium) }
                }

                if (job.tags.isNotEmpty()) {
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        job.tags.take(4).forEach { tag -> ArvanaTag(tag) }
                    }
                }
            }
        }
    }
}
