// data/repository/StickerRepositoryImpl.kt
package com.example.worldcup2026.data.repository

import com.example.worldcup2026.data.local.dao.SectionDao
import com.example.worldcup2026.data.local.dao.StickerDao
import com.example.worldcup2026.data.local.dao.TeamDao
import com.example.worldcup2026.domain.model.AlbumStats
import com.example.worldcup2026.domain.model.Section
import com.example.worldcup2026.domain.model.Sticker
import com.example.worldcup2026.domain.model.Team
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import kotlinx.coroutines.flow.first

@OptIn(ExperimentalCoroutinesApi::class)
class StickerRepositoryImpl @Inject constructor(
    private val sectionDao: SectionDao,
    private val teamDao: TeamDao,
    private val stickerDao: StickerDao
) : StickerRepository {

    override fun getSections(): Flow<List<Section>> =
        sectionDao.getAllSections().flatMapLatest { sections ->
            val sectionFlows = sections.map { section ->
                teamDao.getTeamsBySection(section.id).flatMapLatest { teams ->
                    val teamFlows = teams.map { team ->
                        stickerDao.getStickersByTeam(team.id).map { stickers ->
                            team.toDomain(stickers.map { it.toDomain() })
                        }
                    }
                    if (teamFlows.isEmpty()) {
                        val prefix = when (section.name) {
                            "Coca-Cola" -> "CC"
                            else -> "FWC"
                        }
                        stickerDao.getSpecialStickersByPrefix(prefix).map { stickers ->
                            section.toDomain(stickers = stickers.map { it.toDomain() })
                        }
                    } else {
                        combine(teamFlows) { teamsArray ->
                            section.toDomain(teams = teamsArray.toList())
                        }
                    }
                }
            }
            combine(sectionFlows) { it.toList() }
        }

    override fun getTeamWithStickers(teamId: Long): Flow<Team> =
        teamDao.getTeamById(teamId).flatMapLatest { team ->
            stickerDao.getStickersByTeam(teamId).map { stickers ->
                team.toDomain(stickers.map { it.toDomain() })
            }
        }

    override fun getSpecialStickers(): Flow<List<Sticker>> =
        stickerDao.getSpecialStickers().map { list -> list.map { it.toDomain() } }

    override fun searchStickers(query: String): Flow<List<Sticker>> =
        stickerDao.searchStickers(query).map { list -> list.map { it.toDomain() } }
    override fun getDuplicateStickers(): Flow<List<Sticker>> =
        stickerDao.searchStickers("")
            .map { stickers ->
                stickers
                    .map { it.toDomain() }
                    .filter { sticker -> sticker.quantity > 1 }
            }

    override fun getMissingStickers(): Flow<List<Sticker>> =
        stickerDao.searchStickers("")
            .map { stickers ->
                stickers
                    .map { it.toDomain() }
                    .filter { sticker ->
                        !sticker.isOwned || sticker.quantity == 0
                    }
            }

    override fun getStats(): Flow<AlbumStats> =
        combine(
            stickerDao.getTotalCount(),
            stickerDao.getOwnedCount(),
            stickerDao.getMissingCount(),
            stickerDao.getDuplicateCount()
        ) { total, owned, missing, duplicates ->
            AlbumStats(
                totalCount = total,
                ownedCount = owned,
                missingCount = missing,
                duplicateCount = duplicates ?: 0
            )
        }

    override suspend fun toggleSticker(stickerId: Long, isOwned: Boolean, quantity: Int) {
        stickerDao.updateOwnership(stickerId, isOwned, quantity)
    }

    override suspend fun resetAll() = stickerDao.resetAll()
    override suspend fun resetTeam(teamId: Long) = stickerDao.resetByTeam(teamId)
}