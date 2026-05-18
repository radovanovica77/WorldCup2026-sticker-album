package com.example.worldcup2026.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.worldcup2026.data.local.entity.TeamEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface TeamDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertAll(teams: List<TeamEntity>): List<Long>

    @Query("SELECT * FROM teams WHERE sectionId = :sectionId ORDER BY orderIndex ASC")
    fun getTeamsBySection(sectionId: Long): Flow<List<TeamEntity>>

    @Query("SELECT * FROM teams WHERE id = :teamId")
    fun getTeamById(teamId: Long): Flow<TeamEntity>

    @Query("DELETE FROM teams")
    suspend fun deleteAll()
}