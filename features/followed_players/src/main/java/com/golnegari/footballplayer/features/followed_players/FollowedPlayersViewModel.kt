package com.golnegari.footballplayer.features.followed_players

import androidx.lifecycle.viewModelScope
import com.golnegari.footballplayer.core.BaseViewModel
import com.golnegari.footballplayer.domain.repository.PlayerRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FollowedPlayersViewModel @Inject constructor(private val playerRepository: PlayerRepository) :
    BaseViewModel<FollowedPlayersUiModel>(
        FollowedPlayersUiModel()
    ) {

    init {
        consume(dataResult = playerRepository.getFollowedPlayers(), onSuccess = {
            submitUiState(state = uiModel.copy(followedPlayers = it))
        })
    }

    fun onUnFollowPlayerAction(playerName : String) {
       viewModelScope.launch {
           playerRepository.unFollowPlayer(playerName = playerName)
       }
    }

}