package com.golnegari.footballplayer.features.followed_players

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Divider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.golnegari.footballplayer.core.BasePage
import com.golnegari.footballplayer.features.common.components.PlayerItemComponent

@Composable
fun FollowedPlayersScreen(viewModel: FollowedPlayersViewModel = hiltViewModel()) {
    BasePage(content = { data ->
        LazyColumn(modifier = Modifier.fillMaxSize()) {
            if (data.followedPlayers.isEmpty()) {
                item {
                    Box(
                        modifier = Modifier
                            .fillParentMaxSize()
                            .padding(horizontal = 12.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(text = "No Player Found")
                    }
                }
            } else {
                itemsIndexed(data.followedPlayers) { index,player ->
                PlayerItemComponent(
                    modifier = Modifier.fillMaxWidth(),
                    onButtonClicked = {
                        viewModel.onUnFollowPlayerAction(playerName = it.name)
                    }, player = player, buttonTitle = "UnFollow"
                )
                    if (index != data.followedPlayers.lastIndex){
                        Divider(
                            modifier = Modifier.fillMaxWidth(),
                            thickness = 1.dp,
                            color = Color.LightGray
                        )
                    }
            }

            }
        }
    }, uiModel = viewModel.uiStateFlow)
}