package com.golnegari.footballplayer.data.repositoryImpl.di

import com.golnegari.footballplayer.data.repositoryImpl.PlayerRepositoryImpl
import com.golnegari.footballplayer.domain.repository.PlayerRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindPlayerRepository(impl: PlayerRepositoryImpl): PlayerRepository


}