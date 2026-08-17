package jp.co.recruit.arvanawork.data.api

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import com.google.gson.Gson
import com.google.gson.annotations.SerializedName
import dagger.hilt.android.qualifiers.ApplicationContext
import jp.co.recruit.arvanawork.util.Constants
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import okhttp3.Authenticator
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import okhttp3.Response
import okhttp3.Route
import javax.inject.Inject
import javax.inject.Singleton

private data class RefreshBody(val refreshToken: String)
private data class TokenData(val accessToken: String, val refreshToken: String)
private data class RefreshResp(val success: Boolean, val data: TokenData?)

@Singleton
class TokenAuthenticator @Inject constructor(
    @ApplicationContext private val context: Context
) : Authenticator {
    private val gson = Gson()
    private val refreshClient = OkHttpClient()

    override fun authenticate(route: Route?, response: Response): Request? {
        // 既にリトライ済みなら無限ループを防ぐ
        if (response.request.header("X-Retry") != null) return null

        val refreshToken = runBlocking {
            context.dataStore.data.first()[stringPreferencesKey(Constants.Prefs.REFRESH_TOKEN)]
        } ?: return null

        val body = gson.toJson(RefreshBody(refreshToken))
            .toRequestBody("application/json".toMediaType())

        val refreshRequest = Request.Builder()
            .url(Constants.BASE_URL + "auth/refresh")
            .post(body)
            .build()

        val refreshResponse = try {
            refreshClient.newCall(refreshRequest).execute()
        } catch (_: Exception) { return null }

        if (!refreshResponse.isSuccessful) return null

        val parsed = try {
            gson.fromJson(refreshResponse.body?.string(), RefreshResp::class.java)
        } catch (_: Exception) { return null }

        val newAccess = parsed?.data?.accessToken ?: return null
        val newRefresh = parsed?.data?.refreshToken ?: return null

        runBlocking {
            context.dataStore.edit { prefs ->
                prefs[stringPreferencesKey(Constants.Prefs.ACCESS_TOKEN)] = newAccess
                prefs[stringPreferencesKey(Constants.Prefs.REFRESH_TOKEN)] = newRefresh
            }
        }

        return response.request.newBuilder()
            .header("Authorization", "Bearer $newAccess")
            .header("X-Retry", "true")
            .build()
    }
}
