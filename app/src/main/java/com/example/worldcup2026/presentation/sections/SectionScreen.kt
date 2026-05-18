package com.example.worldcup2026.presentation.sections

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.worldcup2026.domain.model.SectionType
import com.example.worldcup2026.domain.model.Sticker
import com.example.worldcup2026.domain.model.Team
import com.example.worldcup2026.presentation.common.StickerActionDialog
import com.example.worldcup2026.ui.theme.WCCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SectionScreen(
    onTeamClick: (Long) -> Unit,
    onBack: () -> Unit,
    viewModel: SectionsViewModel = hiltViewModel()
) {
    val state by viewModel.uiState.collectAsState()
    var selectedSticker by remember { mutableStateOf<Sticker?>(null) }

    selectedSticker?.let { sticker ->
        StickerActionDialog(
            sticker = sticker,
            onDismiss = { selectedSticker = null },
            onAdd = { viewModel.onStickerAdd(sticker) },
            onRemove = { viewModel.onStickerRemove(sticker) }
        )
    }

    Scaffold(
        containerColor = androidx.compose.ui.graphics.Color.Transparent,
        topBar = {
            TopAppBar(
                title = { Text(state.section?.name ?: "") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = androidx.compose.ui.graphics.Color.Transparent,
                    titleContentColor = MaterialTheme.colorScheme.onBackground,
                    navigationIconContentColor = MaterialTheme.colorScheme.onBackground
                )
            )
        }
    ) { padding ->
        val section = state.section

        if (state.isLoading || section == null) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
            return@Scaffold
        }

        when (section.type) {
            SectionType.GROUP -> {
                LazyColumn(
                    modifier = Modifier.fillMaxSize().padding(padding),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(section.teams) { team ->
                        TeamRowCard(team = team, onClick = { onTeamClick(team.id) })
                    }
                }
            }
            else -> {
                LazyColumn(
                    modifier = Modifier.fillMaxSize().padding(padding),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(section.stickers) { sticker ->
                        SpecialStickerRow(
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
fun SpecialStickerRow(sticker: Sticker, onClick: () -> Unit) {
    val containerColor = when {
        !sticker.isOwned -> MaterialTheme.colorScheme.surface.copy(alpha = 0.82f)
        sticker.quantity > 1 -> MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.9f)
        else -> MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.9f)
    }

    WCCard(modifier = Modifier.fillMaxWidth(), onClick = onClick) {
        Row(
            Modifier.padding(12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(Modifier.weight(1f)) {
                Text(
                    sticker.code,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    sticker.name,
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurface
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

@Composable
fun TeamRowCard(team: Team, onClick: () -> Unit) {
    val progress = if (team.totalCount > 0) team.ownedCount / team.totalCount.toFloat() else 0f

    WCCard(
        modifier = Modifier.fillMaxWidth(),
        onClick = onClick
    ) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Text(text = team.flagEmoji, style = MaterialTheme.typography.headlineSmall)
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Row(
                    Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        team.name,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        "${team.ownedCount}/${team.totalCount}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.Bold
                    )
                }
                Spacer(Modifier.height(4.dp))
                LinearProgressIndicator(
                    progress = { progress },
                    modifier = Modifier.fillMaxWidth(),
                    color = MaterialTheme.colorScheme.primary,
                    trackColor = MaterialTheme.colorScheme.outline
                )
            }
        }
    }
}