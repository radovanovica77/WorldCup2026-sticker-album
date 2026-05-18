package com.example.worldcup2026.presentation.home

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.worldcup2026.domain.model.Section
import com.example.worldcup2026.domain.model.SectionType
import com.example.worldcup2026.ui.theme.WCCard

@Composable
fun HomeScreen(
    onSectionClick: (Long) -> Unit,
    viewModel: HomeViewModel = hiltViewModel()
) {
    val state by viewModel.uiState.collectAsState()

    if (state.isLoading) {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
        }
        return
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        item {
            Text(
                text = "FIFA World Cup 2026",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.padding(bottom = 8.dp, top = 8.dp)
            )
        }
        items(state.sections) { section ->
            SectionCard(section = section, onClick = { onSectionClick(section.id) })
        }
    }
}

@Composable
fun SectionCard(section: Section, onClick: () -> Unit) {
    val totalStickers = when (section.type) {
        SectionType.GROUP -> section.teams.sumOf { it.totalCount }
        else -> section.stickers.size
    }
    val ownedStickers = when (section.type) {
        SectionType.GROUP -> section.teams.sumOf { it.ownedCount }
        else -> section.stickers.count { it.isOwned }
    }
    val progress = if (totalStickers > 0) ownedStickers / totalStickers.toFloat() else 0f

    WCCard(
        modifier = Modifier.fillMaxWidth(),
        onClick = onClick
    ) {
        Column(Modifier.padding(16.dp)) {
            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                val sectionLabel = if (section.teams.isNotEmpty()) {
                    val codes = section.teams.joinToString(", ") { it.groupCode.uppercase() }
                    "${section.name} ($codes)"
                } else {
                    section.name
                }

                Text(
                    text = sectionLabel,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = "$ownedStickers/$totalStickers",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold
                )
            }
            Spacer(Modifier.height(8.dp))
            LinearProgressIndicator(
                progress = { progress },
                modifier = Modifier.fillMaxWidth(),
                color = MaterialTheme.colorScheme.primary,
                trackColor = MaterialTheme.colorScheme.outline
            )
        }
    }
}