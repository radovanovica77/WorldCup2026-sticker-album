package com.example.worldcup2026.domain.usecase

import com.example.worldcup2026.data.repository.StickerRepository
import javax.inject.Inject

class ToggleStickerUseCase @Inject constructor(
    private val repository: StickerRepository
) {
    suspend operator fun invoke(stickerId: Long, isOwned: Boolean, quantity: Int) =
        repository.toggleSticker(stickerId, isOwned, quantity)
}