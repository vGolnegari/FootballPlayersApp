package com.golnegari.footballplayer.features.player_list

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Divider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.golnegari.footballplayer.core.BasePage
import com.golnegari.footballplayer.domain.model.League
import com.golnegari.footballplayer.features.common.components.PlayerItemComponent

@Composable
fun PlayerListScreen(viewModel: PlayerListViewModel = hiltViewModel()) {
    BasePage(content = { data ->
        LazyColumn(content = {
            items(data.list) { leagueWithPlayers ->
                LeagueHeaderComponent(
                    league = leagueWithPlayers.league,
                    modifier = Modifier.fillMaxWidth()
                )
                leagueWithPlayers.players.forEachIndexed { index,  player ->
                    PlayerItemComponent(
                        player = player, onButtonClicked = {viewModel.onFollowPlayerAction(player = it)},
                        modifier = Modifier.fillMaxWidth(),
                        buttonTitle = "Follow"
                    )
                    if (index != leagueWithPlayers.players.lastIndex) {
                        Divider(
                            modifier = Modifier.fillMaxWidth(), thickness = 1.dp,
                            color = Color.LightGray
                        )
                    }
                }
            }
        })
    }, uiModel = viewModel.uiStateFlow)
}

@Composable
private fun LeagueHeaderComponent(modifier: Modifier = Modifier, league: League) {
    Row(
        modifier = modifier
            .background(color = Color.LightGray)
            .padding(horizontal = 8.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(text = league.name)
    }
}

