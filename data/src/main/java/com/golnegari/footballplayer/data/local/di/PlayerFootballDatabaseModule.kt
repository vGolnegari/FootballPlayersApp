package com.golnegari.footballplayer.data.local.di

import android.content.Context
import androidx.room.Room
import com.golnegari.footballplayer.data.local.PlayerDao
import com.golnegari.footballplayer.data.local.PlayerFootballDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object PlayerFootballDatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(
        @ApplicationContext appContext: Context
    ): PlayerFootballDatabase {
        return Room.databaseBuilder(
            appContext,
            PlayerFootballDatabase::class.java,
            "PlayerFootball.db"
        ).build()
    }

    @Provides
    fun providePlayerDao(database: PlayerFootballDatabase): PlayerDao =
        database.playerDao()
}
