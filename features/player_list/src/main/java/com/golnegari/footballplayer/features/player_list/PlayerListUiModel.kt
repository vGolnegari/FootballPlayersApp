package com.golnegari.footballplayer.features.player_list

import androidx.paging.PagingData
import com.golnegari.footballplayer.core.UiModel
import com.golnegari.footballplayer.domain.model.LeagueWithPlayers
import com.golnegari.footballplayer.domain.model.PlayerSortType
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

data class PlayerListUiModel(
    val sortedList: Flow<PagingData<LeagueWithPlayers>> = flowOf(),
    val currentSortType: PlayerSortType = PlayerSortType.ALL,
) : UiModel