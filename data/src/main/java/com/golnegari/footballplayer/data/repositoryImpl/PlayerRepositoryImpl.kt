package com.golnegari.footballplayer.data.repositoryImpl

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.golnegari.footballplayer.data.local.PlayerDao
import com.golnegari.footballplayer.data.mapper.mapToDomain
import com.golnegari.footballplayer.data.mapper.mapToEntity
import com.golnegari.footballplayer.data.remote.api.FootballPlayerApi
import com.golnegari.footballplayer.data.remote.pageSource.PlayerPagingSource
import com.golnegari.footballplayer.data.remote.pageSource.SortingPlayerSource
import com.golnegari.footballplayer.domain.basemodel.base.DataResult
import com.golnegari.footballplayer.domain.model.LeagueWithPlayers
import com.golnegari.footballplayer.domain.model.Player
import com.golnegari.footballplayer.domain.model.PlayerSortType
import com.golnegari.footballplayer.domain.repository.PlayerRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class PlayerRepositoryImpl @Inject constructor(
    private val api: FootballPlayerApi,
    private val playerDao: PlayerDao,
) : PlayerRepository {

    override fun getPlayers(
        sortType: PlayerSortType
    ): Flow<PagingData<LeagueWithPlayers>> {
        return if (sortType == PlayerSortType.ALL) {
            Pager(
                config = PagingConfig(pageSize = 10),
                pagingSourceFactory = { PlayerPagingSource(api = api) }).flow
        } else {
            Pager(
                config = PagingConfig(pageSize = 5, prefetchDistance = 2),
                pagingSourceFactory = { SortingPlayerSource(api = api, sortType = sortType) }).flow
        }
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