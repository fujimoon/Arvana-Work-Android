package jp.co.recruit.arvanawork.data.socket

import android.content.Context
import androidx.datastore.preferences.core.stringPreferencesKey
import com.google.gson.Gson
import dagger.hilt.android.qualifiers.ApplicationContext
import io.socket.client.IO
import io.socket.client.Socket
import jp.co.recruit.arvanawork.data.api.dataStore
import jp.co.recruit.arvanawork.data.model.Message
import jp.co.recruit.arvanawork.util.Constants
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SocketManager @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private val scope = CoroutineScope(Dispatchers.IO + SupervisorJob())
    private var socket: Socket? = null
    private val gson = Gson()

    private val _newMessageFlow = MutableSharedFlow<Message>(extraBufferCapacity = 16)
    val newMessageFlow: SharedFlow<Message> = _newMessageFlow.asSharedFlow()

    fun connect(chatId: String) {
        val token = runBlocking {
            context.dataStore.data.first()[stringPreferencesKey(Constants.Prefs.ACCESS_TOKEN)]
        } ?: return

        socket?.disconnect()
        socket?.off()

        val opts = IO.Options().apply { auth = mapOf("token" to token) }

        socket = IO.socket("http://10.0.2.2:3000", opts)
        socket?.on(Socket.EVENT_CONNECT) {
            socket?.emit("join_chat", chatId)
        }
        socket?.on("new_message") { args ->
            if (args.isNotEmpty()) {
                try {
                    val message = gson.fromJson(args[0].toString(), Message::class.java)
                    scope.launch { _newMessageFlow.emit(message) }
                } catch (_: Exception) {}
            }
        }
        socket?.connect()
    }

    fun disconnect() {
        socket?.disconnect()
        socket?.off()
        socket = null
    }
}
