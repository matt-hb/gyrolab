package hu.bme.aut.android.gyrolab.data.score.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import hu.bme.aut.android.gyrolab.model.Gamemode

@Entity(tableName = "high_scores")
data class HighScore(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    var userName: String,
    var score: Int,
    var timestamp: Long = System.currentTimeMillis(),
    var gamemode: Gamemode
)