package jp.co.recruit.arvanawork.util

object Constants {
    // エミュレータからホストPCへのアクセス
    const val BASE_URL = "http://10.0.2.2:3000/api/v1/"

    object Prefs {
        const val ACCESS_TOKEN = "access_token"
        const val REFRESH_TOKEN = "refresh_token"
        const val USER_ID = "user_id"
        const val USER_EMAIL = "user_email"
        const val USER_ROLE = "user_role"
    }
}
