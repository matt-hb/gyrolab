package hu.bme.aut.android.gyrolab.ui.screens.game

import android.graphics.PointF

data class GameState(
    var gamePhase: Phase = Phase.LOADING,
    var score: Int = 0,
    var timeLeft: Int = 30,
    var countdown: Int = 3,
    val crosshair: PointF = PointF(0f, 0f),
    val targets: MutableSet<PointF> = mutableSetOf()
)

enum class Phase {
    LOADING,
    COUNTDOWN,
    PLAYING,
    POST_GAME
}
