package jp.co.recruit.arvanawork.data.model

data class DailyReport(
    val id: String,
    val authorId: String,
    val recipientId: String,
    val date: String,
    val content: String,
    val completedTasks: List<String>,
    val challenges: String?,
    val nextDayPlan: String?,
    val workHours: Double,
    val status: String,
    val coverageScore: Double?,
    val author: ReportAuthor?,
    val createdAt: String
) {
    val statusDisplay: String
        get() = when (status) {
            "SUBMITTED" -> "送信済み"
            "READ" -> "既読"
            "ACKNOWLEDGED" -> "確認済み"
            else -> status
        }
}

data class ReportAuthor(
    val id: String,
    val employeeProfile: MinProfile?
) {
    data class MinProfile(val displayName: String, val avatarUrl: String?)
}

data class CreateReportRequest(
    val recipientId: String,
    val date: String,
    val content: String,
    val completedTasks: List<String>,
    val challenges: String?,
    val nextDayPlan: String?,
    val workHours: Double
)
