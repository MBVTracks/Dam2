package com.example.composemultipantallamiguelbarruz.data.local.di

import android.content.Context
import androidx.room.Room
import com.example.composemultipantallamiguelbarruz.data.local.AppDataBase
import com.example.composemultipantallamiguelbarruz.data.local.dao.AlbumDao
import com.example.composemultipantallamiguelbarruz.data.local.dao.ArtistDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
    @Singleton
    @Provides
    fun provideAppDatabase(@ApplicationContext appContext: Context): AppDataBase {
        return Room.databaseBuilder(
            appContext,
            AppDataBase::class.java,
            "app.db"
        )   .fallbackToDestructiveMigration()
            .build()
    }

    @Provides
    fun providesArtistDao(appDataBase: AppDataBase): ArtistDao{
        return appDataBase.artistDao()
    }

    @Provides
    fun providesAlbumDao(appDataBase: AppDataBase): AlbumDao {
        return appDataBase.albumDao()
    }
}