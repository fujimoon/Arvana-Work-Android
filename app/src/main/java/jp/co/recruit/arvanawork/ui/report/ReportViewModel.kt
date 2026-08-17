package jp.co.recruit.arvanawork.ui.report

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import jp.co.recruit.arvanawork.data.model.*
import jp.co.recruit.arvanawork.data.repository.ReportRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ReportViewModel @Inject constructor(private val reportRepository: ReportRepository) : ViewModel() {
    private val _reports = MutableStateFlow<List<DailyReport>>(emptyList())
    val reports: StateFlow<List<DailyReport>> = _reports.asStateFlow()
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()
    private val _submitSuccess = MutableStateFlow(false)
    val submitSuccess: StateFlow<Boolean> = _submitSuccess.asStateFlow()

    init { loadReports() }

    fun loadReports() {
        viewModelScope.launch {
            _isLoading.value = true
            reportRepository.getDailyReports().onSuccess { _reports.value = it }
            _isLoading.value = false
        }
    }

    fun submitReport(recipientId: String, date: String, content: String, tasks: List<String>, challenges: String, nextPlan: String, hours: Double) {
        viewModelScope.launch {
            _isLoading.value = true
            val request = CreateReportRequest(recipientId, date, content, tasks.filter { it.isNotEmpty() }, challenges.ifEmpty { null }, nextPlan.ifEmpty { null }, hours)
            reportRepository.createDailyReport(request).onSuccess { report ->
                report?.let { _reports.value = listOf(it) + _reports.value }
                _submitSuccess.value = true
            }
            _isLoading.value = false
        }
    }

    fun resetSubmitSuccess() { _submitSuccess.value = false }
}
