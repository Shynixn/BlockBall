package com.github.shynixn.blockball.impl.service

import com.github.shynixn.blockball.entity.LeaderBoardStats
import com.github.shynixn.blockball.entity.PlayerInformation
import kotlin.test.Test
import kotlin.test.assertEquals

class LeaderBoardCalculatorTest {
    @Test
    fun completedGameAveragesExcludeGoalsFromUnfinishedGames() {
        val board = LeaderBoardStats()
        val player = PlayerInformation().apply {
            playerName = "Alex"
            statsMeta.joinedGames = 4
            statsMeta.playedGames = 2
            statsMeta.scoredGoals = 10
            statsMeta.scoredOwnGoals = 4
            statsMeta.scoredGoalsFull = 3
            statsMeta.scoredOwnGoalsFull = 1
        }

        LeaderBoardCalculator.addPlayer(player, board)

        assertEquals(1.5F, board.topTenGoalsPerGameFull.single().second)
        assertEquals(0.5F, board.topTenOwnGoalsPerGameFull.single().second)
        assertEquals(2.0F, board.topTenTotalGoalsPerGameFull.single().second)
        assertEquals(2.5F, board.topTenGoalsPerGame.single().second)
        assertEquals(1.0F, board.topTenOwnGoalsPerGame.single().second)
        assertEquals(3.5F, board.topTenTotalGoalsPerGame.single().second)
    }

    @Test
    fun noCompletedGamesHaveZeroAverages() {
        val board = LeaderBoardStats()
        val player = PlayerInformation().apply {
            statsMeta.joinedGames = 1
            statsMeta.scoredGoals = 1
        }

        LeaderBoardCalculator.addPlayer(player, board)

        assertEquals(0.0F, board.topTenGoalsPerGameFull.single().second)
        assertEquals(0.0F, board.topTenOwnGoalsPerGameFull.single().second)
        assertEquals(0.0F, board.topTenTotalGoalsPerGameFull.single().second)
    }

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
