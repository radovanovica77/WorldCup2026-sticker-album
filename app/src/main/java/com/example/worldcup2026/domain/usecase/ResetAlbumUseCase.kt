package com.example.worldcup2026.domain.usecase

import com.example.worldcup2026.data.repository.StickerRepository
import javax.inject.Inject

class ResetAlbumUseCase @Inject constructor(
    private val repository: StickerRepository
) {
    suspend operator fun invoke() = repository.resetAll()
    suspend fun byTeam(teamId: Long) = repository.resetTeam(teamId)
}