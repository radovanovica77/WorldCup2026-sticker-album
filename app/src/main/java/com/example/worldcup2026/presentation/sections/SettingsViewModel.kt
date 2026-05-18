package com.example.worldcup2026.presentation.sections

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.worldcup2026.domain.model.Section
import com.example.worldcup2026.domain.model.Sticker
import com.example.worldcup2026.domain.usecase.GetSectionsUseCase
import com.example.worldcup2026.domain.usecase.ToggleStickerUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

data class SectionsUiState(
    val section: Section? = null,
    val isLoading: Boolean = true
)

@HiltViewModel
class SectionsViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    getSections: GetSectionsUseCase,
    private val toggleSticker: ToggleStickerUseCase
) : ViewModel() {

    private val sectionId: Long = checkNotNull(savedStateHandle["sectionId"])

    val uiState: StateFlow<SectionsUiState> = getSections()
        .map { sections ->
            SectionsUiState(
                section = sections.find { it.id == sectionId },
                isLoading = false
            )
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), SectionsUiState())

    fun onStickerAdd(sticker: Sticker) = viewModelScope.launch {
        toggleSticker(sticker.id, isOwned = true, quantity = sticker.quantity + 1)
    }

    fun onStickerRemove(sticker: Sticker) = viewModelScope.launch {
        if (sticker.quantity > 1) {
            toggleSticker(sticker.id, isOwned = true, quantity = sticker.quantity - 1)
        } else {
            toggleSticker(sticker.id, isOwned = false, quantity = 0)
        }
    }
}