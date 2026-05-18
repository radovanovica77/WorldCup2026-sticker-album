package com.example.worldcup2026.data.local

import androidx.room.TypeConverter
import com.example.worldcup2026.data.local.entity.SectionType
import com.example.worldcup2026.data.local.entity.StickerType

class Converters {

    @TypeConverter
    fun fromSectionType(value: SectionType): String = value.name

    @TypeConverter
    fun toSectionType(value: String): SectionType = SectionType.valueOf(value)

    @TypeConverter
    fun fromStickerType(value: StickerType): String = value.name

    @TypeConverter
    fun toStickerType(value: String): StickerType = StickerType.valueOf(value)
}