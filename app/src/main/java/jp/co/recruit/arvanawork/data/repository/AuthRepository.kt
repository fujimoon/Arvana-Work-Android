package jp.co.recruit.arvanawork.data.repository

import jp.co.recruit.arvanawork.data.api.ApiService
import jp.co.recruit.arvanawork.data.model.*
import javax.inject.Inject

class AuthRepository @Inject constructor(private val api: ApiService) {
    suspend fun login(email: String, password: String): Result<AuthResponse> {
        return try {
            val response = api.login(LoginRequest(email, password))
            if (response.isSuccessful && response.body()?.data != null) {
                Result.success(response.body()!!.data!!)
            } else {
                Result.failure(Exception(response.body()?.message ?: "ログインに失敗しました"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun register(email: String, password: String, role: String, myNumber: String?): Result<AuthResponse> {
        return try {
            val response = api.register(RegisterRequest(email, password, role, myNumber))
            if (response.isSuccessful && response.body()?.data != null) {
                Result.success(response.body()!!.data!!)
            } else {
                Result.failure(Exception(response.body()?.message ?: "登録に失敗しました"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getMyProfile(): Result<ProfileResponse> {
        return try {
            val response = api.getMyProfile()
            if (response.isSuccessful && response.body()?.data != null) {
                Result.success(response.body()!!.data!!)
            } else {
                Result.failure(Exception("プロフィールの取得に失敗しました"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
