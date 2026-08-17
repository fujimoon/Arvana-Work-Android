package jp.co.recruit.arvanawork.data.api

import jp.co.recruit.arvanawork.data.model.*
import retrofit2.Response
import retrofit2.http.*

data class ApiResponse<T>(
    val success: Boolean,
    val data: T?,
    val message: String?
)

data class SendMessageRequest(val content: String)

interface ApiService {
    // Auth
    @POST("auth/login")
    suspend fun login(@Body request: LoginRequest): Response<ApiResponse<AuthResponse>>

    @POST("auth/register")
    suspend fun register(@Body request: RegisterRequest): Response<ApiResponse<AuthResponse>>

    // Profile
    @GET("profile/me")
    suspend fun getMyProfile(): Response<ApiResponse<ProfileResponse>>

    @PUT("profile/employee")
    suspend fun updateEmployeeProfile(@Body data: Map<String, Any>): Response<ApiResponse<EmployeeProfile>>

    @PUT("profile/employer")
    suspend fun updateEmployerProfile(@Body data: Map<String, Any>): Response<ApiResponse<EmployerProfile>>

    // Jobs
    @GET("jobs")
    suspend fun getJobs(): Response<ApiResponse<List<Job>>>

    @GET("jobs/search")
    suspend fun searchJobs(
        @Query("q") query: String?,
        @Query("location") location: String?
    ): Response<ApiResponse<List<Job>>>

    @GET("jobs/matching")
    suspend fun getMatchingJobs(): Response<ApiResponse<List<Job>>>

    @GET("jobs/{id}")
    suspend fun getJob(@Path("id") id: String): Response<ApiResponse<Job>>

    @POST("jobs/{id}/apply")
    suspend fun applyJob(@Path("id") id: String, @Body request: ApplyRequest): Response<ApiResponse<Application>>

    // Chats
    @GET("chats")
    suspend fun getChats(): Response<ApiResponse<List<Chat>>>

    @GET("chats/{id}/messages")
    suspend fun getMessages(@Path("id") chatId: String): Response<ApiResponse<List<Message>>>

    @POST("chats/{id}/messages")
    suspend fun sendMessage(@Path("id") chatId: String, @Body request: SendMessageRequest): Response<ApiResponse<Message>>

    // Memos
    @GET("memos")
    suspend fun getMemos(): Response<ApiResponse<List<WorkMemo>>>

    @POST("memos")
    suspend fun createMemo(@Body request: CreateMemoRequest): Response<ApiResponse<WorkMemo>>

    @DELETE("memos/{id}")
    suspend fun deleteMemo(@Path("id") id: String): Response<ApiResponse<Unit>>

    // Daily Reports
    @GET("daily-reports")
    suspend fun getDailyReports(): Response<ApiResponse<List<DailyReport>>>

    @POST("daily-reports")
    suspend fun createDailyReport(@Body request: CreateReportRequest): Response<ApiResponse<DailyReport>>
}
