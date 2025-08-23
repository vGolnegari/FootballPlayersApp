package com.golnegari.footballplayer.domain.repository

import com.golnegari.footballplayer.domain.basemodel.base.BaseListResponseDomain
import com.golnegari.footballplayer.domain.model.LeagueWithPlayers
import com.golnegari.footballplayer.domain.basemodel.base.DataResult
import com.golnegari.footballplayer.domain.model.Player
import kotlinx.coroutines.flow.Flow

interface PlayerRepository {

    fun getPlayers(page: Int = 1): Flow<DataResult<BaseListResponseDomain<LeagueWithPlayers>>>

    suspend fun followPlayer(player: Player)

    suspend fun unFollowPlayer(playerName : String)

    fun getFollowedPlayers(): Flow<DataResult<List<Player>>>
}