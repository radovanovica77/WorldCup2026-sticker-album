package com.example.worldcup2026.presentation.search

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.worldcup2026.domain.model.Sticker
import com.example.worldcup2026.domain.usecase.SearchStickersUseCase
import com.example.worldcup2026.domain.usecase.ToggleStickerUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class SearchUiState(
    val query: String = "",
    val results: List<Sticker> = emptyList()
)

@OptIn(FlowPreview::class, ExperimentalCoroutinesApi::class)
@HiltViewModel
class SearchViewModel @Inject constructor(
    private val searchStickers: SearchStickersUseCase,
    private val toggleSticker: ToggleStickerUseCase
) : ViewModel() {

    private val _query = MutableStateFlow("")

    val uiState: StateFlow<SearchUiState> = _query
        .debounce(300)
        .flatMapLatest { query ->
            searchStickers(query).map { SearchUiState(query = query, results = it) }
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), SearchUiState())

    fun onQueryChange(query: String) { _query.value = query }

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