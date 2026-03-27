package hu.bme.aut.android.gyrolab.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable
import java.util.UUID

sealed interface Screen : NavKey {
    @Serializable
    data object Menu : Screen

    @Serializable
    data class TrackingGamemode(val id: String = UUID.randomUUID().toString()) : Screen

    @Serializable
    data class JumpsGamemode(val id: String = UUID.randomUUID().toString()) : Screen

    @Serializable
    data object Settings : Screen

    @Serializable
    data object Leaderboard : Screen
}
