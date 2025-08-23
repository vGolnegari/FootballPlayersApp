package com.golnegari.footballplayer.data.repositoryImpl

import com.golnegari.footballplayer.data.local.PlayerDao
import com.golnegari.footballplayer.data.mapper.mapToDomain
import com.golnegari.footballplayer.data.mapper.mapToEntity
import com.golnegari.footballplayer.data.remote.api.FootballPlayerApi
import com.golnegari.footballplayer.data.util.RequestWrapper
import com.golnegari.footballplayer.domain.basemodel.base.BaseListResponseDomain
import com.golnegari.footballplayer.domain.basemodel.base.DataResult
import com.golnegari.footballplayer.domain.model.LeagueWithPlayers
import com.golnegari.footballplayer.domain.model.Player
import com.golnegari.footballplayer.domain.repository.PlayerRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onStart
import javax.inject.Inject

class PlayerRepositoryImpl @Inject constructor(
    private val requestWrapper: RequestWrapper,
    private val api: FootballPlayerApi,
    private val playerDao: PlayerDao,
) : PlayerRepository {

    override fun getPlayers(page: Int): Flow<DataResult<BaseListResponseDomain<LeagueWithPlayers>>> {
        return requestWrapper.apiWrapper(
            suspend { api.fetchPlayers(page = page) },
            mapper = { dto -> dto.mapToDomain() })
    }

    override suspend fun followPlayer(player: Player) {
        playerDao.insertPlayer(player = player.mapToEntity())
    }

    override suspend fun unFollowPlayer(playerName : String) {
        playerDao.deletePlayer(playerName = playerName)
    }

    override fun getFollowedPlayers(): Flow<DataResult<List<Player>>> =
        playerDao.getAllPlayers().map { players ->
            DataResult.Success(players.map { it.mapToDomain() })
        }

}