// domain/model/AlbumStats.kt
package com.example.worldcup2026.domain.model

data class AlbumStats(
    val totalCount: Int,
    val ownedCount: Int,
    val missingCount: Int,
    val duplicateCount: Int
) {
    val completionPercent: Float
        get() = if (totalCount > 0) ownedCount / totalCount.toFloat() * 100f else 0f
}