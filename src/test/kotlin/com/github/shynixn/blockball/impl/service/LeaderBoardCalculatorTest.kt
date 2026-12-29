package com.github.shynixn.blockball.impl.service

import com.github.shynixn.blockball.entity.LeaderBoardStats
import com.github.shynixn.blockball.entity.PlayerInformation
import kotlin.test.Test
import kotlin.test.assertEquals

class LeaderBoardCalculatorTest {
    @Test
    fun winRateRanksEachPlayerOnceByGamesJoined() {
        val board = LeaderBoardStats()
        val player = PlayerInformation().apply {
            playerName = "Alex"
            statsMeta.joinedGames = 4
            statsMeta.playedGames = 2
            statsMeta.winsAmount = 1
        }

        LeaderBoardCalculator.addPlayer(player, board)

        assertEquals(listOf("Alex" to 0.25F), board.topTenWinRate)
    }

    @Test
    fun winRateKeepsTenDistinctPlayers() {
        val board = LeaderBoardStats()
        for (wins in 0..10) {
            val player = PlayerInformation().apply {
                playerName = "Player$wins"
                statsMeta.joinedGames = 10
                statsMeta.playedGames = 10
                statsMeta.winsAmount = wins
            }
            LeaderBoardCalculator.addPlayer(player, board)
        }

        assertEquals((10 downTo 1).map { "Player$it" }, board.topTenWinRate.map { it.first })
    }
}
