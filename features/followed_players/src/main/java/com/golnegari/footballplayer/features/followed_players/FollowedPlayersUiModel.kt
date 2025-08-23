package com.golnegari.footballplayer.features.followed_players

import com.golnegari.footballplayer.core.UiModel
import com.golnegari.footballplayer.domain.model.Player

data class FollowedPlayersUiModel(
    val followedPlayers: List<Player> = emptyList()
) : UiModel
