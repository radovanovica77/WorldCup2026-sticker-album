
package com.example.worldcup2026.domain.model

data class Sticker(
    val id: Long,
    val teamId: Long?,
    val code: String,
    val number: Int,
    val name: String,
    val type: StickerType,
    val isOwned: Boolean = false,
    val quantity: Int = 0
)

enum class StickerType { PLAYER, BADGE, PHOTO, SPECIAL }