package hu.bme.aut.android.gyrolab.ui.screens.game.jumps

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
class JumpsGameViewModel @Inject constructor(
    private val controls: IGameControls,
    private val settingsRepo: ISettingsRepository,
    private val scoreRepo: IHighScoreRepository
) : BaseGameViewModel(controls, settingsRepo, scoreRepo) {
    private var lastHitTimeStamp = System.currentTimeMillis()
    private var missedTaps = 0

    override fun tryIncreaseScore() {
        val targets = _gameState.value.targets
        val hit =
            targets.find { target ->
                _gameState.value.crosshair.minus(target).length() <= hitboxSize
            }
        if (hit != null) {
            targets.remove(hit)
            val secondsSinceLastHit = (System.currentTimeMillis() - lastHitTimeStamp) / 1000f
            val addedScore = (150 / secondsSinceLastHit - 2 * missedTaps).toInt().coerceAtLeast(0)
            lastHitTimeStamp = System.currentTimeMillis()
            missedTaps = 0
            _gameState.update {
                it.copy(
                    score = it.score + addedScore,
                    targets = targets
                )
            }
        } else {
            missedTaps++
        }
    }

    override fun initTarget() {
        lastHitTimeStamp = System.currentTimeMillis()
        val newTargets = mutableSetOf<PointF>()
        for (i in 1..3) {
            var point = getRandomPointF()
            while (newTargets.any { check -> check.minus(point).length() <= MAP_WIDTH / 20f }) {
                point = getRandomPointF()
            }
            newTargets.add(point)
        }
        _gameState.update {
            it.copy(targets = newTargets)
        }
    }

    private fun getRandomPointF(): PointF {
        val maxWidthWithoutHitbox = MAP_WIDTH - 2 * hitboxSize
        val maxHeightWithoutHitbox = MAP_HEIGHT - 2 * hitboxSize
        return PointF(
            Random.nextFloat() * maxWidthWithoutHitbox - maxWidthWithoutHitbox / 2f,
            Random.nextFloat() * maxHeightWithoutHitbox - maxHeightWithoutHitbox / 2f
        )
    }

    override fun updateTarget() {
        val targets = _gameState.value.targets
        while (targets.size < 3) {
            var point = getRandomPointF()
            while (targets.any { check -> check.minus(point).length() <= MAP_WIDTH / 20f }) {
                point = getRandomPointF()
            }
            targets.add(point)
        }
        _gameState.update {
            it.copy(targets = targets)
        }
    }

    override fun getHighScore(username: String): HighScore {
        return HighScore(
            userName = username,
            score = _gameState.value.score,
            timestamp = System.currentTimeMillis(),
            gamemode = Gamemode.JUMPS,
        )
    }
}