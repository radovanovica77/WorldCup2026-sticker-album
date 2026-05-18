package com.example.worldcup2026.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.worldcup2026.data.local.entity.SectionEntity
import com.example.worldcup2026.data.local.entity.TeamEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface SectionDao {

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertAll(sections: List<SectionEntity>): List<Long>

    @Query("SELECT * FROM sections ORDER BY orderIndex ASC")
    fun getAllSections(): Flow<List<SectionEntity>>

    @Query("SELECT COUNT(*) FROM sections")
    suspend fun getCount(): Int

    @Query("DELETE FROM sections")
    suspend fun deleteAll()

    @Query("SELECT * FROM teams WHERE sectionId = :sectionId ORDER BY orderIndex ASC")
    fun getTeamsBySection(sectionId: Long): Flow<List<TeamEntity>>
}