
package com.example.worldcup2026.domain.model

data class Team(
    val id: Long,
    val sectionId: Long,
    val name: String,
    val flagEmoji: String,
    val groupCode: String,
    val orderIndex: Int,
    val stickers: List<Sticker> = emptyList(),
    val ownedCount: Int = 0,
    val totalCount: Int = 0
)