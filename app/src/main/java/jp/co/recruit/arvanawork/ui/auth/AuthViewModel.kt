package jp.co.recruit.arvanawork.ui.auth

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import jp.co.recruit.arvanawork.data.api.dataStore
import jp.co.recruit.arvanawork.data.repository.AuthRepository
import jp.co.recruit.arvanawork.util.Constants
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val authRepository: AuthRepository,
    @ApplicationContext private val context: Context
) : ViewModel() {

    private val _isLoggedIn = MutableStateFlow(false)
    val isLoggedIn: StateFlow<Boolean> = _isLoggedIn.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage.asStateFlow()

    private val _userRole = MutableStateFlow("")
    val userRole: StateFlow<String> = _userRole.asStateFlow()

    init {
        viewModelScope.launch {
            context.dataStore.data.collect { prefs ->
                val token = prefs[stringPreferencesKey(Constants.Prefs.ACCESS_TOKEN)]
                _isLoggedIn.value = token != null
                _userRole.value = prefs[stringPreferencesKey(Constants.Prefs.USER_ROLE)] ?: ""
            }
        }
    }

    fun login(email: String, password: String, onSuccess: () -> Unit) {
        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = null
            authRepository.login(email, password)
                .onSuccess { response ->
                    saveAuth(response.accessToken, response.refreshToken, response.user.id, response.user.email, response.user.role)
                    onSuccess()
                }
                .onFailure { _errorMessage.value = it.message }
            _isLoading.value = false
        }
    }

    fun register(email: String, password: String, role: String, myNumber: String?, onSuccess: () -> Unit) {
        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = null
            authRepository.register(email, password, role, myNumber?.ifEmpty { null })
                .onSuccess { response ->
                    saveAuth(response.accessToken, response.refreshToken, response.user.id, response.user.email, response.user.role)
                    onSuccess()
                }
                .onFailure { _errorMessage.value = it.message }
            _isLoading.value = false
        }
    }

    fun logout() {
        viewModelScope.launch {
            context.dataStore.edit { it.clear() }
            _isLoggedIn.value = false
        }
    }

    private suspend fun saveAuth(token: String, refresh: String, id: String, email: String, role: String) {
        context.dataStore.edit { prefs ->
            prefs[stringPreferencesKey(Constants.Prefs.ACCESS_TOKEN)] = token
            prefs[stringPreferencesKey(Constants.Prefs.REFRESH_TOKEN)] = refresh
            prefs[stringPreferencesKey(Constants.Prefs.USER_ID)] = id
            prefs[stringPreferencesKey(Constants.Prefs.USER_EMAIL)] = email
            prefs[stringPreferencesKey(Constants.Prefs.USER_ROLE)] = role
        }
    }
}
