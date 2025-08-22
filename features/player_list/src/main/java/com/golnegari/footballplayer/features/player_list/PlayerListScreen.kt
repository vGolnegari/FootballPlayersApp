package com.golnegari.footballplayer.features.player_list

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Button
import androidx.compose.material3.Divider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.golnegari.footballplayer.core.BasePage
import com.golnegari.footballplayer.domain.model.League
import com.golnegari.footballplayer.domain.model.Player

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
                        player = player, onFollowPlayerClicked = {},
                        modifier = Modifier.fillMaxWidth()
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

@Composable
private fun PlayerItemComponent(
    modifier: Modifier = Modifier,
    player: Player,
    onFollowPlayerClicked: (player: Player) -> Unit
) {
    Row(
        modifier = modifier.padding(horizontal = 12.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(text = player.totalGoals.toString(), color = Color.Black)
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(text = player.name, maxLines = 1)
            Text(text = player.team.name, maxLines = 1)
        }
        Button(onClick = { onFollowPlayerClicked(player) }) {
            Text(text = "Follow")
        }
    }
}