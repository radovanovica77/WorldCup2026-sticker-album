
package com.example.worldcup2026.di

import com.example.worldcup2026.data.repository.StickerRepository
import com.example.worldcup2026.data.repository.StickerRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds @Singleton
    abstract fun bindStickerRepository(impl: StickerRepositoryImpl): StickerRepository
}