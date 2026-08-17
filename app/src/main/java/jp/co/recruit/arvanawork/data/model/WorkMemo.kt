package jp.co.recruit.arvanawork.data.model

data class MemoUser(
    val id: String,
    val email: String,
    val employeeProfile: MemoEmployeeProfile? = null
)

data class MemoEmployeeProfile(
    val displayName: String
)

data class WorkMemo(
    val id: String,
    val userId: String,
    val content: String,
    val tags: List<String>,
    val pinned: Boolean,
    val createdAt: String,
    val updatedAt: String,
    val user: MemoUser? = null
)

data class CreateMemoRequest(
    val content: String,
    val tags: List<String>,
    val pinned: Boolean = false
)
