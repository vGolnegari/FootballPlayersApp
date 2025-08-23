package com.golnegari.footballplayer.data.mapper

import com.golnegari.footballplayer.data.local.PlayerEntity
import com.golnegari.footballplayer.data.local.TeamEntity
import com.golnegari.footballplayer.domain.model.Player
import com.golnegari.footballplayer.domain.model.Team

fun Player.mapToEntity() = PlayerEntity(
    name = name,
    totalGoals = totalGoals,
    team = team.mapToEntity()
)

fun Team.mapToEntity() = TeamEntity(
    name = name,
    rank = rank
)

fun PlayerEntity.mapToDomain() = Player(
    name = name,
    totalGoals = totalGoals,
    team = team.mapToDomain()
)

fun TeamEntity.mapToDomain() = Team(
    name = name,
    rank = rank
)

