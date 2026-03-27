package hu.bme.aut.android.gyrolab.ui.screens.game

import android.graphics.PointF
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import hu.bme.aut.android.gyrolab.data.score.entities.HighScore
import hu.bme.aut.android.gyrolab.data.score.repository.IHighScoreRepository
import hu.bme.aut.android.gyrolab.data.settings.UserSettings
import hu.bme.aut.android.gyrolab.data.settings.repository.ISettingsRepository
import hu.bme.aut.android.gyrolab.model.controls.IGameControls
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

const val MAP_WIDTH: Float = 160f
const val MAP_HEIGHT: Float = 90f

abstract class BaseGameViewModel(
    private val controls: IGameControls,
    private val settingsRepo: ISettingsRepository,
    private val scoreRepo: IHighScoreRepository
) : ViewModel() {
    var settings: UserSettings = UserSettings()
    protected val _gameState = MutableStateFlow(GameState())
    val gameState: StateFlow<GameState> = _gameState.asStateFlow()
    val hitboxSize = MAP_HEIGHT / 30f

    private var settingsListenerJob: Job? = null
    private var sensorListenerJob: Job? = null

    init {
        viewModelScope.launch {
            settingsListenerJob = launch {
                settingsRepo.userSettings.collect { newSettings -> settings = newSettings }
            }
            delay(1500)

            _gameState.update { it.copy(gamePhase = Phase.COUNTDOWN) }
            for (i in 3 downTo 1) {
                _gameState.update { it.copy(countdown = i) }
                delay(1000)
            }
            _gameState.update { it.copy(countdown = 0) }


            _gameState.update { it.copy(gamePhase = Phase.PLAYING) }
            initTarget()

            sensorListenerJob = launch {
                controls.getInputReadings().collect { sensor ->
                    movePlayer(sensor.x, sensor.y)

                    updateTarget()
                }
            }
            for (i in 30 downTo 1) {
                _gameState.update { it.copy(timeLeft = i) }
                delay(1000)
            }
            _gameState.update { it.copy(timeLeft = 0) }

            sensorListenerJob?.cancel()
            _gameState.update { it.copy(gamePhase = Phase.POST_GAME) }
        }
    }

    fun submitScore(username: String) {
        val highScore = getHighScore(username)
        viewModelScope.launch {
            scoreRepo.insertHighScore(highScore)
        }
    }

    protected fun movePlayer(xVel: Float, yVel: Float) {
        val newX =
            Math.clamp(
                _gameState.value.crosshair.x + (xVel - settings.xOffset) * settings.sensitivity * 2f,
                -MAP_WIDTH / 2f,
                MAP_WIDTH / 2f
            )
        val newY =
            Math.clamp(
                _gameState.value.crosshair.y + (yVel - settings.yOffset) * settings.sensitivity * 2f,
                -MAP_HEIGHT / 2f,
                MAP_HEIGHT / 2f
            )

        _gameState.update {
            it.copy(
                crosshair = PointF(newX, newY)
            )
        }
    }

    abstract fun tryIncreaseScore()
    abstract fun initTarget()
    protected abstract fun updateTarget()
    protected abstract fun getHighScore(username: String): HighScore
}

