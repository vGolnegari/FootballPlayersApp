package com.golnegari.footballplayer.data.repositoryImpl

import android.util.Log
import com.golnegari.footballplayer.data.mapper.mapToDomain
import com.golnegari.footballplayer.data.remote.api.FootballPlayerApi
import com.golnegari.footballplayer.data.util.RequestWrapper
import com.golnegari.footballplayer.domain.model.LeagueWithPlayers
import com.golnegari.footballplayer.domain.repository.PlayerRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class PlayerRepositoryImpl @Inject constructor(
    private val requestWrapper: RequestWrapper,
    private val api: FootballPlayerApi
) : PlayerRepository {

    override fun getPlayers(page: Int): Flow<com.golnegari.footballplayer.domain.basemodel.base.DataResult<com.golnegari.footballplayer.domain.basemodel.base.BaseListResponseDomain<LeagueWithPlayers>>> {
        return requestWrapper.apiWrapper(
            suspend { api.fetchPlayers(page = page) },
            mapper = { dto -> dto.mapToDomain() })
    }
}