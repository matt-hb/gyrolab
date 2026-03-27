package hu.bme.aut.android.gyrolab.data.score.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import hu.bme.aut.android.gyrolab.data.score.entities.HighScore
import kotlinx.coroutines.flow.Flow

@Dao
interface ScoreDao {

    @Query("SELECT * FROM high_scores")
    fun getHighScores(): Flow<List<HighScore>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertHighScore(highScore: HighScore)

    @Query("DELETE FROM high_scores WHERE id = :id")
    suspend fun deleteHighScore(id: Int)

    @Query("DELETE FROM high_scores")
    suspend fun clearAll()

}