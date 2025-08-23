package com.golnegari.footballplayer.features.player_list

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Divider
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.paging.LoadState
import androidx.paging.compose.collectAsLazyPagingItems
import com.golnegari.footballplayer.core.BasePage
import com.golnegari.footballplayer.domain.model.League
import com.golnegari.footballplayer.domain.model.PlayerSortType
import com.golnegari.footballplayer.features.common.components.PlayerItemComponent

@Composable
fun PlayerListScreen(viewModel: PlayerListViewModel = hiltViewModel()) {
    BasePage(content = { data ->
        val pagingItems = data.sortedList.collectAsLazyPagingItems()

        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            PlayerOrderChips(
                selectedOption = data.currentSortType,
                onOptionSelected = { viewModel.onSortTypeChanged(sortType = it) })
            LazyColumn(modifier = Modifier.weight(1f),content = {
                if (pagingItems.loadState.refresh == LoadState.Loading) {
                    item {
                        Box(modifier = Modifier.fillParentMaxSize(), contentAlignment = Alignment.Center) {
                            CircularProgressIndicator()
                        }
                    }
                }
                items(pagingItems.itemCount) { index ->
                    pagingItems[index]?.league?.let { league ->
                        LeagueHeaderComponent(
                            league = league,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                    pagingItems[index]?.players?.let { players ->
                        players.forEachIndexed { index, player ->
                            PlayerItemComponent(
                                player = player,
                                onButtonClicked = { viewModel.onFollowPlayerAction(player = it) },
                                modifier = Modifier.fillMaxWidth(),
                                buttonTitle = "Follow"
                            )
                            if (index != players.lastIndex) {
                                Divider(
                                    modifier = Modifier.fillMaxWidth(), thickness = 1.dp,
                                    color = Color.LightGray
                                )
                            }
                        }
                    }
                }
                if (pagingItems.loadState.append == LoadState.Loading) {
                    item {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp),
                            contentAlignment = Alignment.Center
                        ) {

                            CircularProgressIndicator()
                        }
                    }
                }
            })
        }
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
        Text(text = "${league.name} - Rank(${league.rank})")
    }
}

@Composable
fun PlayerOrderChips(
    modifier: Modifier = Modifier,
    selectedOption: PlayerSortType,
    onOptionSelected: (PlayerSortType) -> Unit
) {
    Column(modifier = modifier.padding(8.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
        PlayerSortType.values().forEach { option ->
            FilterChip(
                selected = option == selectedOption,
                onClick = { onOptionSelected(option) },
                label = { Text(text = option.name)},
                modifier = Modifier.padding(horizontal = 8.dp)
            )
        }
    }
}

