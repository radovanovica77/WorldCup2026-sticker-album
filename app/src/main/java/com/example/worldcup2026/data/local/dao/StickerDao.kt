package com.example.worldcup2026.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.worldcup2026.data.local.entity.StickerEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface StickerDao {

    // CREATE
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertAll(stickers: List<StickerEntity>)

    // READ
    @Query("SELECT * FROM stickers WHERE teamId = :teamId ORDER BY number ASC")
    fun getStickersByTeam(teamId: Long): Flow<List<StickerEntity>>

    @Query("SELECT * FROM stickers WHERE teamId IS NULL ORDER BY number ASC")
    fun getSpecialStickers(): Flow<List<StickerEntity>>

    @Query("SELECT * FROM stickers ORDER BY code ASC")
    fun getAllStickers(): Flow<List<StickerEntity>>

    @Query("SELECT * FROM stickers WHERE code LIKE '%' || :query || '%' OR name LIKE '%' || :query || '%'")
    fun searchStickers(query: String): Flow<List<StickerEntity>>

    // UPDATE
    @Update
    suspend fun updateSticker(sticker: StickerEntity)

    @Query("UPDATE stickers SET isOwned = :isOwned, quantity = :quantity WHERE id = :id")
    suspend fun updateOwnership(id: Long, isOwned: Boolean, quantity: Int)

    @Query("UPDATE stickers SET isOwned = 0, quantity = 0")
    suspend fun resetAll()

    @Query("UPDATE stickers SET isOwned = 0, quantity = 0 WHERE teamId = :teamId")
    suspend fun resetByTeam(teamId: Long)

    // STATS
    @Query("SELECT COUNT(*) FROM stickers")
    fun getTotalCount(): Flow<Int>

    @Query("SELECT COUNT(*) FROM stickers WHERE isOwned = 1")
    fun getOwnedCount(): Flow<Int>

    @Query("SELECT SUM(quantity) - COUNT(*) FROM stickers WHERE quantity > 1")
    fun getDuplicateCount(): Flow<Int>

    @Query("SELECT COUNT(*) FROM stickers WHERE isOwned = 0")
    fun getMissingCount(): Flow<Int>

    @Query("SELECT * FROM stickers WHERE teamId IS NULL AND code LIKE :prefix || '%' ORDER BY number ASC")
    fun getSpecialStickersByPrefix(prefix: String): Flow<List<StickerEntity>>

    @Query("SELECT COUNT(*) FROM stickers")
    suspend fun getCount(): Int

    @Query("DELETE FROM stickers")
    suspend fun deleteAll()
}