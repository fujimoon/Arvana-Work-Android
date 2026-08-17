package jp.co.recruit.arvanawork.data.repository

import jp.co.recruit.arvanawork.data.api.ApiService
import jp.co.recruit.arvanawork.data.model.*
import javax.inject.Inject

class ReportRepository @Inject constructor(private val api: ApiService) {
    suspend fun getDailyReports(): Result<List<DailyReport>> = runCatching {
        api.getDailyReports().body()?.data ?: emptyList()
    }

    suspend fun createDailyReport(request: CreateReportRequest): Result<DailyReport?> = runCatching {
        api.createDailyReport(request).body()?.data
    }
}
