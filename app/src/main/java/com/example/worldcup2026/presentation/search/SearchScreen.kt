package com.example.worldcup2026.presentation.search

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.worldcup2026.domain.model.Sticker
import com.example.worldcup2026.domain.model.StickerType
import com.example.worldcup2026.presentation.common.StickerActionDialog
import com.example.worldcup2026.ui.theme.WCCard

@Composable
fun SearchScreen(viewModel: SearchViewModel = hiltViewModel()) {
    val state by viewModel.uiState.collectAsState()
    var localQuery by remember { mutableStateOf("") }
    var selectedSticker by remember { mutableStateOf<Sticker?>(null) }

    selectedSticker?.let { sticker ->
        StickerActionDialog(
            sticker = sticker,
            onDismiss = { selectedSticker = null },
            onAdd = { viewModel.onStickerAdd(sticker) },
            onRemove = { viewModel.onStickerRemove(sticker) }
        )
    }

    Column(Modifier.fillMaxSize().padding(16.dp)) {
        OutlinedTextField(
            value = localQuery,
            onValueChange = { input ->
                localQuery = input
                viewModel.onQueryChange(input)
            },
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text("Pretraži sličice...") },
            leadingIcon = { Icon(Icons.Default.Search, null) },
            singleLine = true,
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = MaterialTheme.colorScheme.primary,
                unfocusedBorderColor = MaterialTheme.colorScheme.outline,
                focusedTextColor = MaterialTheme.colorScheme.onBackground,
                unfocusedTextColor = MaterialTheme.colorScheme.onBackground,
                cursorColor = MaterialTheme.colorScheme.primary,
                focusedContainerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.7f),
                unfocusedContainerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.5f)
            )
        )
        Spacer(Modifier.height(12.dp))

        when {
            localQuery.isEmpty() -> {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text(
                        "Ukucaj ime igrača ili kod sličice",
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            state.results.isEmpty() -> {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text(
                        "Nema rezultata za \"$localQuery\"",
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            else -> {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    items(state.results, key = { it.id }) { sticker ->
                        SearchStickerRow(
                            sticker = sticker,
                            onClick = { selectedSticker = sticker }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun SearchStickerRow(sticker: Sticker, onClick: () -> Unit) {
    WCCard(
        modifier = Modifier.fillMaxWidth(),
        onClick = onClick
    ) {
        Row(Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = when (sticker.type) {
                    StickerType.BADGE -> "🏅"
                    StickerType.PHOTO -> "📸"
                    StickerType.SPECIAL -> "⭐"
                    StickerType.PLAYER -> "👤"
                },
                style = MaterialTheme.typography.titleMedium
            )
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(
                    sticker.name,
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    sticker.code,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.primary
                )
            }
            when {
                !sticker.isOwned -> {}
                sticker.quantity > 1 -> Badge(
                    containerColor = MaterialTheme.colorScheme.tertiary
                ) { Text("×${sticker.quantity}") }
                else -> Badge { Text("✓") }
            }
        }
    }
}