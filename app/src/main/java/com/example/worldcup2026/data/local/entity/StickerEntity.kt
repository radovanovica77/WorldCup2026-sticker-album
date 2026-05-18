package com.example.worldcup2026.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "stickers",
    foreignKeys = [
        ForeignKey(
            entity = TeamEntity::class,
            parentColumns = ["id"],
            childColumns = ["teamId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [
        Index("teamId"),
        Index(value = ["code"], unique = true)
    ]
)
data class StickerEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val teamId: Long?,
    val code: String,
    val number: Int,
    val name: String,
    val type: StickerType,
    val isOwned: Boolean = false,
    val quantity: Int = 0
)