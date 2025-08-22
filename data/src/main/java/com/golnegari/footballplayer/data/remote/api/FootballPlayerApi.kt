package com.golnegari.footballplayer.data.remote.api

import com.golnegari.footballplayer.data.remote.dto.BaseListResponseDto
import com.golnegari.footballplayer.data.remote.dto.LeagueWithPlayersDto
import ir.logicbase.mockfit.Mock
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface FootballPlayerApi {
    @GET("players")
    suspend fun fetchPlayers(@Query("page") page: Int = 4): Response<BaseListResponseDto<LeagueWithPlayersDto>>
}