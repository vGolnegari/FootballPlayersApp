package com.golnegari.footballplayer.features.player_list

import android.util.Log
import androidx.lifecycle.viewModelScope
import com.golnegari.footballplayer.core.BaseViewModel
import com.golnegari.footballplayer.domain.model.Player
import com.golnegari.footballplayer.domain.repository.PlayerRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PlayerListViewModel @Inject constructor(private val playerRepository: PlayerRepository) :
    BaseViewModel<PlayerListUiModel>(PlayerListUiModel()) {

    init {
        consume(dataResult = playerRepository.getPlayers(page = 1), onSuccess = {
            submitUiState(state = uiModel.updatePlayerList(result = it))
        })
    }

    fun onFollowPlayerAction(player : Player) {
        viewModelScope.launch{
            playerRepository.followPlayer(player = player)
        }
    }
}