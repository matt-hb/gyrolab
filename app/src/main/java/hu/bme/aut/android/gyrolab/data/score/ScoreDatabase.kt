package hu.bme.aut.android.gyrolab.data.score

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import hu.bme.aut.android.gyrolab.data.score.converters.GamemodeConverter
import hu.bme.aut.android.gyrolab.data.score.dao.ScoreDao
import hu.bme.aut.android.gyrolab.data.score.entities.HighScore

@Database(entities = [HighScore::class], version = 1)
@TypeConverters(GamemodeConverter::class)
abstract class ScoreDatabase : RoomDatabase() {
    abstract val scoreDao: ScoreDao
}