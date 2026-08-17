package jp.co.recruit.arvanawork.data.repository

import jp.co.recruit.arvanawork.data.api.ApiService
import jp.co.recruit.arvanawork.data.model.*
import javax.inject.Inject

class MemoRepository @Inject constructor(private val api: ApiService) {
    suspend fun getMemos(): Result<List<WorkMemo>> = runCatching {
        val response = api.getMemos()
        if (!response.isSuccessful) {
            throw Exception("HTTP ${response.code()}: ${response.message()}")
        }
        response.body()?.data ?: emptyList()
    }

    suspend fun createMemo(content: String, tags: List<String>): Result<WorkMemo?> = runCatching {
        val response = api.createMemo(CreateMemoRequest(content, tags))
        if (!response.isSuccessful) {
            throw Exception("HTTP ${response.code()}: ${response.message()}")
        }
        response.body()?.data
    }

    suspend fun deleteMemo(id: String): Result<Unit> = runCatching {
        api.deleteMemo(id)
        Unit
    }
}
