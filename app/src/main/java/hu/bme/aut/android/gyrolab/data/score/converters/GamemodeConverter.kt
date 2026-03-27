package hu.bme.aut.android.gyrolab.data.score.converters

import androidx.room.TypeConverter
import hu.bme.aut.android.gyrolab.model.Gamemode

object GamemodeConverter {

    @TypeConverter
    fun gamemodeToString(gamemode: Gamemode): String {
        return gamemode.name
    }

    @TypeConverter
    fun stringToGamemode(gamemodeString: String): Gamemode {
        return when(gamemodeString) {
            "TRACKING" -> Gamemode.TRACKING
            "JUMPS" -> Gamemode.JUMPS
            else -> Gamemode.TRACKING
        }
    }
}