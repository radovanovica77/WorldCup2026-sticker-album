// data/repository/Mappers.kt
package com.example.worldcup2026.data.repository

import com.example.worldcup2026.data.local.entity.SectionEntity
import com.example.worldcup2026.data.local.entity.StickerEntity
import com.example.worldcup2026.data.local.entity.TeamEntity
import com.example.worldcup2026.domain.model.Section
import com.example.worldcup2026.domain.model.SectionType
import com.example.worldcup2026.domain.model.Sticker
import com.example.worldcup2026.domain.model.StickerType
import com.example.worldcup2026.domain.model.Team

fun StickerEntity.toDomain() = Sticker(
    id = id,
    teamId = teamId,
    code = code,
    number = number,
    name = name,
    type = type.toDomain(),
    isOwned = isOwned,
    quantity = quantity
)

fun com.example.worldcup2026.data.local.entity.StickerType.toDomain() = when (this) {
    com.example.worldcup2026.data.local.entity.StickerType.PLAYER  -> StickerType.PLAYER
    com.example.worldcup2026.data.local.entity.StickerType.BADGE   -> StickerType.BADGE
    com.example.worldcup2026.data.local.entity.StickerType.PHOTO   -> StickerType.PHOTO
    com.example.worldcup2026.data.local.entity.StickerType.SPECIAL -> StickerType.SPECIAL
}

fun com.example.worldcup2026.data.local.entity.SectionType.toDomain() = when (this) {
    com.example.worldcup2026.data.local.entity.SectionType.INTRO      -> SectionType.INTRO
    com.example.worldcup2026.data.local.entity.SectionType.GROUP      -> SectionType.GROUP
    com.example.worldcup2026.data.local.entity.SectionType.COCA_COLA  -> SectionType.COCA_COLA
    com.example.worldcup2026.data.local.entity.SectionType.FIFA_MUSEUM -> SectionType.FIFA_MUSEUM
}

fun TeamEntity.toDomain(stickers: List<Sticker> = emptyList()) = Team(
    id = id,
    sectionId = sectionId,
    name = name,
    flagEmoji = flagEmoji,
    groupCode = groupName,
    orderIndex = orderIndex,
    stickers = stickers,
    ownedCount = stickers.count { it.isOwned },
    totalCount = stickers.size
)

fun SectionEntity.toDomain(
    teams: List<Team> = emptyList(),
    stickers: List<Sticker> = emptyList()
) = Section(
    id = id,
    name = name,
    type = type.toDomain(),
    orderIndex = orderIndex,
    teams = teams,
    stickers = stickers
)