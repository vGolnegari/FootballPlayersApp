package com.golnegari.footballplayer.data.local

import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.golnegari.footballplayer.data.remote.api.FootballPlayerApi
import com.golnegari.footballplayer.data.remote.dto.BaseListResponseDto
import com.golnegari.footballplayer.data.remote.dto.LeagueWithPlayersDto
import com.golnegari.footballplayer.data.repositoryImpl.PlayerRepositoryImpl
import com.golnegari.footballplayer.domain.basemodel.base.DataResult
import com.golnegari.footballplayer.domain.model.Player
import com.golnegari.footballplayer.domain.model.Team
import com.golnegari.footballplayer.domain.repository.PlayerRepository
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test
import retrofit2.Response

class FollowUnFollowTest {


    private lateinit var db: PlayerFootballDatabase
    private lateinit var dao: PlayerDao
    private lateinit var repository: PlayerRepository

    @Before
    fun setup() {
        db = Room.inMemoryDatabaseBuilder(
            ApplicationProvider.getApplicationContext(),
            PlayerFootballDatabase::class.java
        ).allowMainThreadQueries().build()
        dao = db.playerDao()
        val fakeApi : FootballPlayerApi = object : FootballPlayerApi{
            override suspend fun fetchPlayers(page: Int): Response<BaseListResponseDto<LeagueWithPlayersDto>> {
                TODO("Not yet implemented")
            }
        }
        repository = PlayerRepositoryImpl(api = fakeApi, playerDao = dao)
    }

    @After
    fun teardown() {
        db.close()
    }

    @Test
    fun followPlayer_insertsToDb_and_getFollowedPlayers_returnsIt() = runTest {
        val player = Player(
            name = "Robert Lewandowski",
            totalGoals = 15,
            team = Team(name = "Barcelona", rank = 1)
        )

        repository.followPlayer(player)
        val result = repository.getFollowedPlayers().first()
        assertTrue(result is DataResult.Success)
        val playerList = (result as DataResult.Success).data
        assertTrue(playerList.any { it.name == "Robert Lewandowski" && it.team.name == "Barcelona" })
    }

    @Test
    fun unFollowPlayer_removesFromDb() = runTest {
        val player = Player(
            name = "Saka",
            totalGoals = 15,
            team = Team(name = "Arsenal", rank = 1)
        )
        repository.followPlayer(player)
        repository.unFollowPlayer(player.name)
        val result = repository.getFollowedPlayers().first()
        assertTrue(result is DataResult.Success)
        val playerList = (result as DataResult.Success).data
        assertTrue(playerList.none { it.name == "Saka" })
    }
}
