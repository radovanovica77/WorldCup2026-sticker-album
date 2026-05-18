package com.example.worldcup2026.presentation.stats

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.worldcup2026.domain.model.Sticker
import com.example.worldcup2026.domain.model.StickerType
import com.example.worldcup2026.ui.theme.WCCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DuplicatesScreen(
    onBack: () -> Unit,
    viewModel: DuplicatesViewModel = hiltViewModel()
) {
    val state by viewModel.uiState.collectAsState()

    Scaffold(
        containerColor = Color.Transparent,
        topBar = {
            TopAppBar(
                title = { Text("Duplikati") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Transparent,
                    titleContentColor = MaterialTheme.colorScheme.onBackground,
                    navigationIconContentColor = MaterialTheme.colorScheme.onBackground
                )
            )
        }
    ) { padding ->
        when {
            state.isLoading -> {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            }
            state.duplicates.isEmpty() -> {
                Box(
                    Modifier.fillMaxSize().padding(padding),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("🎉", style = MaterialTheme.typography.displayMedium)
                        Spacer(Modifier.height(8.dp))
                        Text(
                            "Nemaš duplikata!",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
            else -> {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding)
                ) {
                    // Filter chips
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState())
                            .padding(horizontal = 16.dp, vertical = 8.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        // "Svi" chip
                        FilterChip(
                            selected = state.selectedTeam == null,
                            onClick = { viewModel.onTeamSelected(null) },
                            label = { Text("Svi (${state.duplicates.size})") },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.primary,
                                selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                            )
                        )

                        // Tim chipovi
                        state.availableTeams.forEach { team ->
                            val count = state.duplicates.count { sticker ->
                                sticker.code.replace(Regex("[0-9]"), "") == team
                            }
                            FilterChip(
                                selected = state.selectedTeam == team,
                                onClick = { viewModel.onTeamSelected(team) },
                                label = { Text("$team ($count)") },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = MaterialTheme.colorScheme.primary,
                                    selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                                )
                            )
                        }
                    }

                    // Broj rezultata
                    Text(
                        text = if (state.selectedTeam == null) {
                            "${state.filteredDuplicates.size} sličica sa duplikatima"
                        } else {
                            "${state.filteredDuplicates.size} duplikata — ${state.selectedTeam}"
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
                    )

                    // Lista
                    LazyColumn(
                        contentPadding = PaddingValues(
                            start = 16.dp,
                            end = 16.dp,
                            bottom = 16.dp
                        ),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(
                            state.filteredDuplicates,
                            key = { it.id }
                        ) { sticker ->
                            DuplicateRow(
                                sticker = sticker,
                                onRemoveOne = { viewModel.onRemoveOne(sticker) }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun DuplicateRow(sticker: Sticker, onRemoveOne: () -> Unit) {
    WCCard(modifier = Modifier.fillMaxWidth()) {
        Row(
            Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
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
            Badge(
                containerColor = MaterialTheme.colorScheme.tertiary,
                modifier = Modifier.padding(end = 8.dp)
            ) {
                Text("×${sticker.quantity - 1}", fontWeight = FontWeight.Bold)
            }
            IconButton(onClick = onRemoveOne) {
                Icon(
                    Icons.Default.Remove,
                    contentDescription = "Ukloni jedan",
                    tint = MaterialTheme.colorScheme.error
                )
            }
        }
    }
}