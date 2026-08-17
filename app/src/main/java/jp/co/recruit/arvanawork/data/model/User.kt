package jp.co.recruit.arvanawork.data.model

import com.google.gson.annotations.SerializedName

data class User(
    val id: String,
    val email: String,
    val role: String
)

data class EmployeeProfile(
    val id: String,
    val userId: String,
    val firstName: String,
    val lastName: String,
    val displayName: String,
    val bio: String?,
    val skills: List<String>,
    val experienceYears: Int,
    val preferredJobType: String?,
    val location: String?,
    val hourlyRate: Double?,
    val avatarUrl: String?,
    val isAvailable: Boolean
) {
    val fullName get() = "$lastName $firstName"
}

data class EmployerProfile(
    val id: String,
    val userId: String,
    val companyName: String,
    val industry: String,
    val description: String?,
    val address: String?,
    val website: String?,
    val employeeCount: Int?,
    val logoUrl: String?,
    val establishedYear: Int?
)

data class AuthResponse(
    val accessToken: String,
    val refreshToken: String,
    val user: User
)

data class ProfileResponse(
    val id: String,
    val email: String,
    val role: String,
    val employeeProfile: EmployeeProfile?,
    val employerProfile: EmployerProfile?
)

data class LoginRequest(val email: String, val password: String)

data class RegisterRequest(
    val email: String,
    val password: String,
    val role: String,
    val myNumber: String?
)
