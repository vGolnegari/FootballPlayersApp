package com.golnegari.footballplayer.domain.repository

import androidx.paging.PagingData
import com.golnegari.footballplayer.domain.model.LeagueWithPlayers
import com.golnegari.footballplayer.domain.basemodel.base.DataResult
import com.golnegari.footballplayer.domain.model.Player
import com.golnegari.footballplayer.domain.model.PlayerSortType
import kotlinx.coroutines.flow.Flow

interface PlayerRepository {

    fun getPlayers(sortType : PlayerSortType): Flow<PagingData<LeagueWithPlayers>>

    suspend fun followPlayer(player: Player)

    suspend fun unFollowPlayer(playerName : String)

    fun getFollowedPlayers(): Flow<DataResult<List<Player>>>
}