package com.golnegari.footballplayer.features.player_list

import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.golnegari.footballplayer.core.BaseViewModel
import com.golnegari.footballplayer.domain.model.LeagueWithPlayers
import com.golnegari.footballplayer.domain.model.Player
import com.golnegari.footballplayer.domain.model.PlayerSortType
import com.golnegari.footballplayer.domain.repository.PlayerRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PlayerListViewModel @Inject constructor(private val playerRepository: PlayerRepository) :
    BaseViewModel<PlayerListUiModel>(PlayerListUiModel()) {

    init {
        onSortTypeChanged(sortType = PlayerSortType.ALL)
    }

    fun onFollowPlayerAction(player : Player) {
        viewModelScope.launch{
            playerRepository.followPlayer(player = player)
        }
    }

    fun onSortTypeChanged(sortType: PlayerSortType) {
        submitUiState(state = uiModel.copy(currentSortType = sortType))
        val sort: Flow<PagingData<LeagueWithPlayers>> =
            playerRepository.getPlayers(sortType = sortType).cachedIn(viewModelScope)
        submitUiState(state = uiModel.copy(sortedList = sort))
    }

}