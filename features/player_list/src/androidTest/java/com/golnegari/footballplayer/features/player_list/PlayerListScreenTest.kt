package com.golnegari.footballplayer.features.player_list

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.paging.PagingData
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.golnegari.footballplayer.domain.model.League
import com.golnegari.footballplayer.domain.model.LeagueWithPlayers
import com.golnegari.footballplayer.domain.model.Player
import com.golnegari.footballplayer.domain.model.PlayerSortType
import com.golnegari.footballplayer.domain.model.Team
import com.golnegari.footballplayer.domain.repository.PlayerRepository
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import kotlinx.coroutines.flow.flowOf
import org.mockito.kotlin.doReturn
import org.mockito.kotlin.mock

@RunWith(AndroidJUnit4::class)
class PlayerListScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    private val fakePlayers = listOf(
        LeagueWithPlayers(
            league = League("Premier League", "England", 1, 38),
            players = listOf(
                Player(name = "Bryan Mbeumo", totalGoals = 15, team = Team("Brentford", 1)),
                Player(name = "Mohamed Salah", totalGoals = 29, team = Team("Liverpool", 2))
            )
        ),
        LeagueWithPlayers(
            league = League("Austrian Bundesliga", "Austria", 2, 34),
            players = listOf(
                Player(name = "Patrik Mijić", totalGoals = 10, team = Team("TSV Hartberg", 1)),
                Player(name = "Maximilian Entrup", totalGoals = 18, team = Team("LASK Linz", 2))
            )
        )
    )

    @Test
    fun playerListScreen_displaysLeagueWithPlayers() {

        val mockRepo = mock<PlayerRepository> {
            on { getPlayers(PlayerSortType.ALL) } doReturn flowOf(PagingData.from(fakePlayers))
        }

        val viewModel = PlayerListViewModel(mockRepo)

        composeTestRule.setContent {
            PlayerListScreen(viewModel = viewModel)
        }

        composeTestRule.waitForIdle()

        fakePlayers.forEach { leagueWithPlayers ->
            composeTestRule.onNodeWithText("${leagueWithPlayers.league.name} - Rank(${leagueWithPlayers.league.rank})")
            leagueWithPlayers.players.forEach { player ->
                composeTestRule.onNodeWithText("${player.name} - Goals(${player.totalGoals})")
                    .isDisplayed()
                composeTestRule.onNodeWithText("${player.team.name} - Rank(${player.team.rank})")
                    .isDisplayed()
            }
        }


    }


}
