package com.example.myapplication.data.local.di

import android.content.Context
import androidx.room.Room
import com.example.myapplication.data.local.DataBaseApp
import com.example.myapplication.data.local.dao.AlbumDao
import com.example.myapplication.data.local.dao.FormatDao
import com.example.myapplication.data.local.dao.TrackDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
    @Provides
    @Singleton
    fun provideDataBaseApp(@ApplicationContext appContext: Context) : DataBaseApp {
        return Room.databaseBuilder(
            appContext,
            DataBaseApp::class.java,
            "app.db"
        ).build()
    }

    @Provides
    fun providesAlbumDao(dataBaseApp: DataBaseApp) : AlbumDao {
        return dataBaseApp.albumDao()
    }

    @Provides
    fun providesFormatDao(dataBaseApp: DataBaseApp) : FormatDao {
        return dataBaseApp.formatDao()
    }

    @Provides
    fun providesTrackDao(dataBaseApp: DataBaseApp) : TrackDao {
        return dataBaseApp.trackDao()
    }
}