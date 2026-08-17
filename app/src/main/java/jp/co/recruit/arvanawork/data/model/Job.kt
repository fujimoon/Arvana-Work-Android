package jp.co.recruit.arvanawork.data.model

data class Job(
    val id: String,
    val title: String,
    val description: String,
    val requirements: List<String>,
    val benefits: List<String>,
    val location: String?,
    val jobType: String,
    val salaryMin: Double?,
    val salaryMax: Double?,
    val status: String,
    val category: String?,
    val tags: List<String>,
    val requiredSkills: List<String>,
    val viewCount: Int,
    val applyCount: Int,
    val matchScore: Int?,
    val employerProfile: JobEmployerProfile?,
    val createdAt: String
) {
    val salaryRange: String?
        get() = when {
            salaryMin != null && salaryMax != null ->
                "¥${salaryMin.toLong().formatWithComma()} 〜 ¥${salaryMax.toLong().formatWithComma()}"
            salaryMin != null -> "¥${salaryMin.toLong().formatWithComma()}〜"
            salaryMax != null -> "〜¥${salaryMax.toLong().formatWithComma()}"
            else -> null
        }
}

fun Long.formatWithComma(): String = "%,d".format(this)

data class JobEmployerProfile(
    val companyName: String,
    val industry: String,
    val logoUrl: String?
)

data class Application(
    val id: String,
    val jobId: String,
    val status: String,
    val createdAt: String
)

data class ApplyRequest(val coverLetter: String? = null)
