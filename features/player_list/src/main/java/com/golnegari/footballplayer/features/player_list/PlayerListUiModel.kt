package com.golnegari.footballplayer.features.player_list

import com.golnegari.footballplayer.core.UiModel
import com.golnegari.footballplayer.domain.basemodel.base.BaseListResponseDomain
import com.golnegari.footballplayer.domain.model.LeagueWithPlayers

data class PlayerListUiModel(
    val isLoading: Boolean = false,
    val list: List<LeagueWithPlayers> = emptyList()
) : UiModel {


    fun updatePlayerList(result: BaseListResponseDomain<LeagueWithPlayers>): PlayerListUiModel =
        copy(
            list = result.result

        )
}
