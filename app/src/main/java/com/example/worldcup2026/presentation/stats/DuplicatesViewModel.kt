package com.example.worldcup2026.presentation.stats

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.worldcup2026.data.repository.StickerRepository
import com.example.worldcup2026.domain.model.Sticker
import com.example.worldcup2026.domain.usecase.ToggleStickerUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

data class DuplicatesUiState(
    val duplicates: List<Sticker> = emptyList(),
    val filteredDuplicates: List<Sticker> = emptyList(),
    val availableTeams: List<String> = emptyList(),
    val selectedTeam: String? = null,
    val isLoading: Boolean = true
)

@HiltViewModel
class DuplicatesViewModel @Inject constructor(
    private val repository: StickerRepository,
    private val toggleSticker: ToggleStickerUseCase
) : ViewModel() {

    private val _selectedTeam = MutableStateFlow<String?>(null)

    val uiState: StateFlow<DuplicatesUiState> = combine(
        repository.getDuplicateStickers(),
        _selectedTeam
    ) { duplicates, selectedTeam ->
        val teams = duplicates
            .mapNotNull { it.code.replace(Regex("[0-9]"), "").ifEmpty { null } }
            .distinct()
            .sorted()

        val filtered = if (selectedTeam == null) {
            duplicates
        } else {
            duplicates.filter { sticker ->
                sticker.code.replace(Regex("[0-9]"), "") == selectedTeam
            }
        }

        DuplicatesUiState(
            duplicates = duplicates,
            filteredDuplicates = filtered,
            availableTeams = teams,
            selectedTeam = selectedTeam,
            isLoading = false
        )
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), DuplicatesUiState())

    fun onTeamSelected(team: String?) {
        _selectedTeam.value = team
    }

    fun onRemoveOne(sticker: Sticker) = viewModelScope.launch {
        if (sticker.quantity > 1) {
            toggleSticker(sticker.id, isOwned = true, quantity = sticker.quantity - 1)
        } else {
            toggleSticker(sticker.id, isOwned = false, quantity = 0)
        }
    }
}