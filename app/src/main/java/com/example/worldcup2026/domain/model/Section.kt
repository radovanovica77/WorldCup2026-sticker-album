package com.example.worldcup2026.domain.model

data class Section(
    val id: Long,
    val name: String,
    val type: SectionType,
    val orderIndex: Int,
    val teams: List<Team> = emptyList(),
    val stickers: List<Sticker> = emptyList()
)

enum class SectionType { INTRO, GROUP, COCA_COLA, FIFA_MUSEUM }