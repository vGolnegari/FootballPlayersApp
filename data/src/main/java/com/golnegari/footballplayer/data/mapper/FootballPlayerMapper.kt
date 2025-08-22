package com.golnegari.footballplayer.data.mapper

import com.golnegari.footballplayer.data.remote.dto.BaseListResponseDto
import com.golnegari.footballplayer.data.remote.dto.LeagueDto
import com.golnegari.footballplayer.data.remote.dto.LeagueWithPlayersDto
import com.golnegari.footballplayer.data.remote.dto.PlayerDto
import com.golnegari.footballplayer.data.remote.dto.TeamDto
import com.golnegari.footballplayer.domain.basemodel.base.BaseListResponseDomain
import com.golnegari.footballplayer.domain.model.League
import com.golnegari.footballplayer.domain.model.LeagueWithPlayers
import com.golnegari.footballplayer.domain.model.Player
import com.golnegari.footballplayer.domain.model.Team

fun LeagueDto.mapToDomain(): League =
    League(
        name = this.name ?: "",
        country = this.country ?: "",
        rank = this.rank ?: 0,
        totalMatches = this.totalMatches ?: 0
    )

fun TeamDto.mapToDomain(): Team =
    Team(
        name = this.name ?: "",
        rank = this.rank ?: 0
    )

fun PlayerDto.mapToDomain(): Player =
    Player(
        name = this.name ?: "",
        totalGoals = this.totalGoal ?: 0,
        team = this.team?.mapToDomain() ?: Team("", 0)
    )

fun LeagueWithPlayersDto.mapToDomain(): LeagueWithPlayers =
    LeagueWithPlayers(
        league = this.league?.mapToDomain() ?: League("", "", 0, 0),
        players = this.players?.map { it.mapToDomain() } ?: emptyList()
    )

fun BaseListResponseDto<LeagueWithPlayersDto>.mapToDomain(): com.golnegari.footballplayer.domain.basemodel.base.BaseListResponseDomain<LeagueWithPlayers> =
    com.golnegari.footballplayer.domain.basemodel.base.BaseListResponseDomain(
        result = result.map { it.mapToDomain() },
        page = page ?: 0, totalPages = totalPages ?: 0, totalResults = totalPages ?: 0
    )