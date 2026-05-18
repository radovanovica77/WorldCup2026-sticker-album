package com.example.worldcup2026.di

import android.content.Context
import androidx.room.Room
import com.example.worldcup2026.data.local.AppDatabase
import com.example.worldcup2026.data.local.dao.SectionDao
import com.example.worldcup2026.data.local.dao.StickerDao
import com.example.worldcup2026.data.local.dao.TeamDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides @Singleton
    fun provideDatabase(@ApplicationContext ctx: Context): AppDatabase =
        Room.databaseBuilder(ctx, AppDatabase::class.java, "worldcup2026.db")
            .addMigrations(
                AppDatabase.MIGRATION_1_2,
                AppDatabase.MIGRATION_2_3
            )
            .build()

    @Provides fun provideSectionDao(db: AppDatabase): SectionDao = db.sectionDao()
    @Provides fun provideTeamDao(db: AppDatabase): TeamDao = db.teamDao()
    @Provides fun provideStickerDao(db: AppDatabase): StickerDao = db.stickerDao()
}