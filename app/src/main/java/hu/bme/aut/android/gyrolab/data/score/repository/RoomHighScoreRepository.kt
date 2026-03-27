package hu.bme.aut.android.gyrolab.data.score.repository

import hu.bme.aut.android.gyrolab.data.score.dao.ScoreDao
import hu.bme.aut.android.gyrolab.data.score.entities.HighScore
import hu.bme.aut.android.gyrolab.model.Gamemode
import jakarta.inject.Inject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class RoomHighScoreRepository @Inject constructor(
    private val scoreDao: ScoreDao
) : IHighScoreRepository {

    override fun getHighScores(): Flow<List<HighScore>> {
        return scoreDao.getHighScores()
    }

    override fun getGamemodeHighScores(gamemode: Gamemode): Flow<List<HighScore>> {
        return scoreDao.getHighScores().map { it.filter { score -> score.gamemode == gamemode } }
    }

    override fun getGamemodeTopTen(gamemode: Gamemode): Flow<List<HighScore>> {
        return scoreDao.getHighScores().map {
            it
                .filter { item -> item.gamemode == gamemode }
                .sortedByDescending { item -> item.score }
                .take(10)
        }
    }

    override suspend fun insertHighScore(highScore: HighScore) {
        scoreDao.insertHighScore(highScore)
    }

    override suspend fun deleteHighScore(highScore: HighScore) {
        scoreDao.deleteHighScore(highScore.id)
    }

    override suspend fun clearAll() {
        scoreDao.clearAll()
    }
}
