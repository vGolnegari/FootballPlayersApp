package com.golnegari.footballplayer.features.common.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.golnegari.footballplayer.domain.model.Player

@Composable
fun PlayerItemComponent(
    modifier: Modifier = Modifier,
    player: Player,
    buttonTitle : String,
    onButtonClicked: (player: Player) -> Unit
) {
    Row(
        modifier = modifier
            .padding(horizontal = 12.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(text = "${player.name} - Goals(${player.totalGoals})", maxLines = 1)
            Text(text = "${player.team.name} - Rank(${player.team.rank})", maxLines = 1)
        }
        Button(onClick = { onButtonClicked(player) }) {
            Text(text = buttonTitle)
        }
    }
}