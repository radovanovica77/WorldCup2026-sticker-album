package com.example.worldcup2026.domain.usecase

import com.example.worldcup2026.data.repository.StickerRepository
import javax.inject.Inject

class GetSectionsUseCase @Inject constructor(
    private val repository: StickerRepository
) {
    operator fun invoke() = repository.getSections()
}