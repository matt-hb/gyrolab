package hu.bme.aut.android.gyrolab.data.score.repository

import hu.bme.aut.android.gyrolab.data.score.entities.HighScore
import hu.bme.aut.android.gyrolab.model.Gamemode
import kotlinx.coroutines.flow.Flow

interface IHighScoreRepository {
    fun getHighScores(): Flow<List<HighScore>>
    fun getGamemodeHighScores(gamemode: Gamemode): Flow<List<HighScore>>
    fun getGamemodeTopTen(gamemode: Gamemode): Flow<List<HighScore>>
    suspend fun insertHighScore(highScore: HighScore)
    suspend fun deleteHighScore(highScore: HighScore)
    suspend fun clearAll()
}