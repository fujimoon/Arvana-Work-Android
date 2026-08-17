package jp.co.recruit.arvanawork.ui.memo

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import jp.co.recruit.arvanawork.data.model.WorkMemo
import jp.co.recruit.arvanawork.data.repository.MemoRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MemoViewModel @Inject constructor(private val memoRepository: MemoRepository) : ViewModel() {
    private val _memos = MutableStateFlow<List<WorkMemo>>(emptyList())
    val memos: StateFlow<List<WorkMemo>> = _memos.asStateFlow()
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()
    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    init { loadMemos() }

    fun loadMemos() {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            memoRepository.getMemos()
                .onSuccess { _memos.value = it }
                .onFailure { _error.value = "メモの読み込みに失敗しました: ${it.message}" }
            _isLoading.value = false
        }
    }

    fun createMemo(content: String, tags: List<String>) {
        viewModelScope.launch {
            memoRepository.createMemo(content, tags)
                .onSuccess { memo -> memo?.let { _memos.value = listOf(it) + _memos.value } }
                .onFailure { _error.value = "メモの作成に失敗しました" }
        }
    }

    fun deleteMemo(id: String) {
        viewModelScope.launch {
            memoRepository.deleteMemo(id)
                .onSuccess { _memos.value = _memos.value.filter { it.id != id } }
                .onFailure { _error.value = "メモの削除に失敗しました" }
        }
    }
}
