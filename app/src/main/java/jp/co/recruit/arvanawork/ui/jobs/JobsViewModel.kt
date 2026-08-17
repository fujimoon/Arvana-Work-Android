package jp.co.recruit.arvanawork.ui.jobs

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import jp.co.recruit.arvanawork.data.model.Job
import jp.co.recruit.arvanawork.data.repository.JobRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class JobsUiState(
    val jobs: List<Job> = emptyList(),
    val matchingJobs: List<Job> = emptyList(),
    val searchResults: List<Job> = emptyList(),
    val selectedJob: Job? = null,
    val isLoading: Boolean = false,
    val error: String? = null,
    val appliedJobIds: Set<String> = emptySet()
)

@HiltViewModel
class JobsViewModel @Inject constructor(private val jobRepository: JobRepository) : ViewModel() {
    private val _uiState = MutableStateFlow(JobsUiState())
    val uiState: StateFlow<JobsUiState> = _uiState.asStateFlow()

    init { loadJobs() }

    fun loadJobs() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            jobRepository.getJobs().onSuccess { jobs ->
                _uiState.update { it.copy(jobs = jobs, isLoading = false) }
            }.onFailure { e ->
                _uiState.update { it.copy(error = e.message, isLoading = false) }
            }
            jobRepository.getMatchingJobs().onSuccess { jobs ->
                _uiState.update { it.copy(matchingJobs = jobs) }
            }
        }
    }

    fun searchJobs(query: String, location: String?) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            jobRepository.searchJobs(query, location).onSuccess { jobs ->
                _uiState.update { it.copy(searchResults = jobs, isLoading = false) }
            }.onFailure {
                _uiState.update { it.copy(isLoading = false) }
            }
        }
    }

    fun loadJobDetail(id: String) {
        viewModelScope.launch {
            jobRepository.getJob(id).onSuccess { job ->
                _uiState.update { it.copy(selectedJob = job) }
            }
        }
    }

    fun applyJob(id: String) {
        viewModelScope.launch {
            jobRepository.applyJob(id).onSuccess {
                _uiState.update { it.copy(appliedJobIds = it.appliedJobIds + id) }
            }
        }
    }
}
