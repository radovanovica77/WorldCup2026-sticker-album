package com.example.worldcup2026.data.repository

import com.example.worldcup2026.domain.model.AlbumStats
import com.example.worldcup2026.domain.model.Section
import com.example.worldcup2026.domain.model.Sticker
import com.example.worldcup2026.domain.model.Team
import kotlinx.coroutines.flow.Flow

interface StickerRepository {

    fun getSections(): Flow<List<Section>>

    fun getTeamWithStickers(teamId: Long): Flow<Team>

    fun getSpecialStickers(): Flow<List<Sticker>>

    fun searchStickers(query: String): Flow<List<Sticker>>

    fun getStats(): Flow<AlbumStats>

    fun getDuplicateStickers(): Flow<List<Sticker>>

    fun getMissingStickers(): Flow<List<Sticker>>

    suspend fun toggleSticker(
        stickerId: Long,
        isOwned: Boolean,
        quantity: Int
    )

    suspend fun resetAll()

    suspend fun resetTeam(teamId: Long)
}