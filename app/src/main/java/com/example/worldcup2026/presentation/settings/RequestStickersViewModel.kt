package com.example.worldcup2026.presentation.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.worldcup2026.data.repository.StickerRepository
import com.example.worldcup2026.domain.model.Sticker
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.*
import javax.inject.Inject

data class RequestStickersUiState(
    val allStickers: List<Sticker> = emptyList(),
    val selectedStickers: Set<Long> = emptySet(),
    val query: String = ""
)

@OptIn(FlowPreview::class, ExperimentalCoroutinesApi::class)
@HiltViewModel
class RequestStickersViewModel @Inject constructor(
    private val repository: StickerRepository
) : ViewModel() {

    private val _query = MutableStateFlow("")
    private val _selected = MutableStateFlow<Set<Long>>(emptySet())

    val uiState: StateFlow<RequestStickersUiState> = combine(
        _query.debounce(300).flatMapLatest { query ->
            repository.searchStickers(query)
        },
        _selected,
        _query
    ) { stickers, selected, query ->
        RequestStickersUiState(
            allStickers = stickers.filter { !it.isOwned },
            selectedStickers = selected,
            query = query
        )
    }.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5_000),
        RequestStickersUiState()
    )

    fun onQueryChange(query: String) { _query.value = query }

    fun onStickerToggle(id: Long) {
        _selected.value = if (id in _selected.value) {
            _selected.value - id
        } else {
            _selected.value + id
        }
    }

    fun generateShareText(): String {
        val selected = uiState.value.allStickers
            .filter { it.id in uiState.value.selectedStickers }

        return buildString {
            appendLine("⚽ Panini World Cup 2026")
            appendLine()
            appendLine("Tražim sledeće sličice:")
            appendLine()
            selected.forEach { sticker ->
                appendLine("${sticker.code} — ${sticker.name}")
            }
            appendLine()
            appendLine("Ukupno tražim: ${selected.size} sličica")
        }
    }
}