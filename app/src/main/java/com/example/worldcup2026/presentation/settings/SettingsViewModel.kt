package com.example.worldcup2026.presentation.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.worldcup2026.data.repository.AuthRepository
import com.example.worldcup2026.data.repository.StickerRepository
import com.example.worldcup2026.domain.usecase.ResetAlbumUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

data class SettingsUiState(
    val showConfirmDialog: Boolean = false,
    val resetSuccess: Boolean = false
)

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val resetAlbum: ResetAlbumUseCase,
    private val repository: StickerRepository,
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(SettingsUiState())
    val uiState: StateFlow<SettingsUiState> = _uiState.asStateFlow()

    fun onResetClick() {
        _uiState.value = _uiState.value.copy(showConfirmDialog = true)
    }

    fun onConfirmReset() = viewModelScope.launch {
        resetAlbum()
        _uiState.value = SettingsUiState(resetSuccess = true)
    }

    fun onDismissDialog() {
        _uiState.value = _uiState.value.copy(showConfirmDialog = false)
    }

    fun onResetSuccessShown() {
        _uiState.value = _uiState.value.copy(resetSuccess = false)
    }

    suspend fun generateDuplicatesShareText(): String {
        val duplicates = repository.getDuplicateStickers().first()

        if (duplicates.isEmpty()) {
            return "Nemam duplikata u albumu."
        }

        val totalDuplicates = duplicates.sumOf {
            (it.quantity - 1).coerceAtLeast(0)
        }

        return buildString {
            appendLine("⚽ Panini World Cup 2026")
            appendLine()
            appendLine("Moji duplikati:")
            appendLine()
            duplicates.forEach { sticker ->
                val realDuplicates = sticker.quantity - 1
                appendLine("${sticker.code} x$realDuplicates")
            }
            appendLine()
            appendLine("Ukupno duplikata: $totalDuplicates")
        }
    }

    suspend fun generateMissingShareText(): String {
        val missing = repository.getMissingStickers().first()

        if (missing.isEmpty()) {
            return "Album je kompletiran! 🎉"
        }

        return buildString {
            appendLine("⚽ Panini World Cup 2026")
            appendLine()
            appendLine("Nedostajuće sličice:")
            appendLine()
            missing.forEach { sticker ->
                appendLine(sticker.code)
            }
            appendLine()
            appendLine("Ukupno nedostaje: ${missing.size}")
        }
    }

    fun onLogout() = authRepository.logout()
}