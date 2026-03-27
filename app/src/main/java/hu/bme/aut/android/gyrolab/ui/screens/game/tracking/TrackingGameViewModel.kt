package hu.bme.aut.android.gyrolab.ui.screens.game.tracking

import android.graphics.PointF
import androidx.core.graphics.minus
import dagger.hilt.android.lifecycle.HiltViewModel
import hu.bme.aut.android.gyrolab.data.score.entities.HighScore
import hu.bme.aut.android.gyrolab.data.score.repository.IHighScoreRepository
import hu.bme.aut.android.gyrolab.data.settings.repository.ISettingsRepository
import hu.bme.aut.android.gyrolab.model.Gamemode
import hu.bme.aut.android.gyrolab.model.controls.IGameControls
import hu.bme.aut.android.gyrolab.ui.screens.game.BaseGameViewModel
import hu.bme.aut.android.gyrolab.ui.screens.game.MAP_HEIGHT
import hu.bme.aut.android.gyrolab.ui.screens.game.MAP_WIDTH
import jakarta.inject.Inject
import kotlinx.coroutines.flow.update
import kotlin.random.Random

@HiltViewModel
class TrackingGameViewModel @Inject constructor(
    private val controls: IGameControls,
    private val settingsRepo: ISettingsRepository,
    private val scoreRepo: IHighScoreRepository
) : BaseGameViewModel(controls, settingsRepo, scoreRepo) {
    private var comboStartTime = System.currentTimeMillis()
    private var changeDirectionAt = System.currentTimeMillis()
    private var velX = 0f
    private var velY = 0f

    override fun tryIncreaseScore() {
        val target = _gameState.value.targets.elementAt(0)
        val crosshair = _gameState.value.crosshair
        if (target.minus(crosshair).length() <= hitboxSize) {
            val comboHalfSeconds = (System.currentTimeMillis() - comboStartTime) / 1000f / 2f
            val scoreAdded = (comboHalfSeconds * 10).toInt()
                .coerceAtLeast(1)
            _gameState.update {
                it.copy(score = it.score + scoreAdded)
            }
        } else {
            comboStartTime = System.currentTimeMillis()
        }
    }

    override fun initTarget() {
        _gameState.value.targets.clear()
        _gameState.update {
            it.copy(
                targets = mutableSetOf(
                    PointF(
                        Random.nextFloat() * MAP_WIDTH / 2f - MAP_WIDTH / 4f,
                        Random.nextFloat() * MAP_HEIGHT / 2f - MAP_HEIGHT / 4f
                    )
                )
            )
        }
        updateTarget()
    }

    override fun updateTarget() {
        if (System.currentTimeMillis() >= changeDirectionAt) {
            velX = Random.nextFloat() - 0.5f
            velY = Random.nextFloat() - 0.5f
            changeDirectionAt = System.currentTimeMillis() + Random.nextInt(1000, 5000)
        }
        val target = _gameState.value.targets.elementAt(0)
        val newX = target.x + velX
        val newY = target.y + velY

        if (newX < -MAP_WIDTH / 2f + hitboxSize / 2f || newX > MAP_WIDTH / 2.1f - hitboxSize / 2f) velX *= -1
        if (newY < -MAP_HEIGHT / 2f + hitboxSize / 2f || newY > MAP_HEIGHT / 2.1f - hitboxSize / 2f) velY *= -1

        _gameState.update {
            it.copy(
                targets = mutableSetOf(
                    PointF(newX, newY)
                )
            )
        }
        tryIncreaseScore()
    }

    override fun getHighScore(username: String): HighScore {
        return HighScore(
            userName = username,
            score = _gameState.value.score,
            timestamp = System.currentTimeMillis(),
            gamemode = Gamemode.TRACKING,
        )
    }
}