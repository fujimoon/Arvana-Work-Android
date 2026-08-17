package jp.co.recruit.arvanawork.ui.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import jp.co.recruit.arvanawork.data.model.ProfileResponse
import jp.co.recruit.arvanawork.data.repository.AuthRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProfileViewModel @Inject constructor(private val authRepository: AuthRepository) : ViewModel() {
    private val _profile = MutableStateFlow<ProfileResponse?>(null)
    val profile: StateFlow<ProfileResponse?> = _profile.asStateFlow()

    init { loadProfile() }

    fun loadProfile() {
        viewModelScope.launch {
            authRepository.getMyProfile().onSuccess { _profile.value = it }
        }
    }
}
