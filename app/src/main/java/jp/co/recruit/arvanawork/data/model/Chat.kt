package jp.co.recruit.arvanawork.data.model

data class Chat(
    val id: String,
    val participants: List<ChatParticipant>,
    val messages: List<Message>,
    val updatedAt: String
) {
    val displayName: String
        get() = participants.firstOrNull()?.user?.employerProfile?.companyName
            ?: participants.firstOrNull()?.user?.employeeProfile?.displayName
            ?: "Unknown"

    val lastMessage: Message? get() = messages.firstOrNull()
}

data class ChatParticipant(val user: ParticipantUser)

data class ParticipantUser(
    val id: String,
    val email: String,
    val employeeProfile: MinEmployeeProfile?,
    val employerProfile: MinEmployerProfile?
)

data class MinEmployeeProfile(val displayName: String, val avatarUrl: String?)
data class MinEmployerProfile(val companyName: String, val logoUrl: String?)

data class Message(
    val id: String,
    val chatId: String,
    val senderId: String,
    val content: String,
    val createdAt: String,
    val sender: MessageSender?
)

data class MessageSender(
    val id: String,
    val employeeProfile: MinEmployeeProfile?,
    val employerProfile: MinEmployerProfile?
)
