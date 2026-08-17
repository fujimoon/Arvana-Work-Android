package jp.co.recruit.arvanawork.ui.jobs

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import jp.co.recruit.arvanawork.ui.components.*
import jp.co.recruit.arvanawork.ui.theme.ArvanaBlue

@Composable
fun JobSearchScreen(onJobClick: (String) -> Unit) {
    val viewModel: JobsViewModel = hiltViewModel()
    val uiState by viewModel.uiState.collectAsState()
    var query by remember { mutableStateOf("") }
    var location by remember { mutableStateOf("") }

    Column {
        ArvanaTopBar(title = "求人を探す")
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            OutlinedTextField(
                value = query,
                onValueChange = { query = it },
                label = { Text("職種・スキル・キーワード") },
                leadingIcon = { Icon(Icons.Default.Search, null) },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
            OutlinedTextField(
                value = location,
                onValueChange = { location = it },
                label = { Text("勤務地") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
            ArvanaButton(
                text = "検索",
                onClick = { viewModel.searchJobs(query, location.ifEmpty { null }) },
                modifier = Modifier.fillMaxWidth(),
                isLoading = uiState.isLoading
            )
        }

        if (uiState.searchResults.isNotEmpty()) {
            LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                items(uiState.searchResults) { job ->
                    JobCard(job = job, isMatching = false, onClick = { onJobClick(job.id) })
                }
            }
        }
    }
}
