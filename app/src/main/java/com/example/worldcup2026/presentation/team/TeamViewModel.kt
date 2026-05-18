// presentation/team/TeamViewModel.kt
package com.example.worldcup2026.presentation.team

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.worldcup2026.domain.model.Sticker
import com.example.worldcup2026.domain.model.Team
import com.example.worldcup2026.domain.usecase.GetTeamWithStickersUseCase
import com.example.worldcup2026.domain.usecase.ResetAlbumUseCase
import com.example.worldcup2026.domain.usecase.ToggleStickerUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

data class TeamUiState(
    val team: Team? = null,
    val isLoading: Boolean = true
)

@HiltViewModel
class TeamViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    getTeamWithStickers: GetTeamWithStickersUseCase,
    private val toggleSticker: ToggleStickerUseCase,
    private val resetAlbum: ResetAlbumUseCase
) : ViewModel() {

    private val teamId: Long = checkNotNull(savedStateHandle["teamId"])

    val uiState: StateFlow<TeamUiState> = getTeamWithStickers(teamId)
        .map { TeamUiState(team = it, isLoading = false) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), TeamUiState())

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

    fun resetTeam() = viewModelScope.launch { resetAlbum.byTeam(teamId) }
}