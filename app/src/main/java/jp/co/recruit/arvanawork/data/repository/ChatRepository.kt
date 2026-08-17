package jp.co.recruit.arvanawork.data.repository

import jp.co.recruit.arvanawork.data.api.ApiService
import jp.co.recruit.arvanawork.data.api.SendMessageRequest
import jp.co.recruit.arvanawork.data.model.*
import javax.inject.Inject

class ChatRepository @Inject constructor(private val api: ApiService) {
    suspend fun getChats(): Result<List<Chat>> = runCatching {
        val response = api.getChats()
        if (!response.isSuccessful) throw Exception("チャット一覧の取得に失敗しました (${response.code()})")
        response.body()?.data ?: emptyList()
    }

    suspend fun getMessages(chatId: String): Result<List<Message>> = runCatching {
        val response = api.getMessages(chatId)
        if (!response.isSuccessful) throw Exception("メッセージの取得に失敗しました (${response.code()})")
        response.body()?.data ?: emptyList()
    }

    suspend fun sendMessage(chatId: String, content: String): Result<Message> = runCatching {
        val response = api.sendMessage(chatId, SendMessageRequest(content))
        if (!response.isSuccessful) throw Exception("メッセージの送信に失敗しました (${response.code()})")
        response.body()?.data ?: throw Exception("レスポンスが空です")
    }
}
