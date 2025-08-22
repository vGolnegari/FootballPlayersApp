package com.golnegari.footballplayer.data.remote.di

import com.golnegari.footballplayer.data.remote.api.FootballPlayerApi
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit

@Module(includes = [NetworkModule::class])
@InstallIn(SingletonComponent::class)
object ApiModule {

    @Provides
    fun provideFootballPlayerApi(retrofit: Retrofit): FootballPlayerApi =
        retrofit.create(FootballPlayerApi::class.java)

}