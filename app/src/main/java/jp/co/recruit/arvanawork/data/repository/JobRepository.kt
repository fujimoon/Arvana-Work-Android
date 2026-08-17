package jp.co.recruit.arvanawork.data.repository

import jp.co.recruit.arvanawork.data.api.ApiService
import jp.co.recruit.arvanawork.data.model.*
import javax.inject.Inject

class JobRepository @Inject constructor(private val api: ApiService) {
    suspend fun getJobs(): Result<List<Job>> = runCatching {
        api.getJobs().body()?.data ?: emptyList()
    }

    suspend fun searchJobs(query: String, location: String?): Result<List<Job>> = runCatching {
        api.searchJobs(query, location).body()?.data ?: emptyList()
    }

    suspend fun getMatchingJobs(): Result<List<Job>> = runCatching {
        api.getMatchingJobs().body()?.data ?: emptyList()
    }

    suspend fun getJob(id: String): Result<Job?> = runCatching {
        api.getJob(id).body()?.data
    }

    suspend fun applyJob(id: String): Result<Application?> = runCatching {
        api.applyJob(id, ApplyRequest()).body()?.data
    }
}
