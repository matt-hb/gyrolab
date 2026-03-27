package hu.bme.aut.android.gyrolab.ui.screens.settings

import androidx.compose.ui.graphics.Color
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import hu.bme.aut.android.gyrolab.data.settings.UserSettings
import hu.bme.aut.android.gyrolab.data.settings.repository.ISettingsRepository
import hu.bme.aut.android.gyrolab.model.controls.IGameControls
import hu.bme.aut.android.gyrolab.model.controls.Input
import jakarta.inject.Inject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val settingsRepository: ISettingsRepository,
    private val controls: IGameControls
) : ViewModel() {
    var settings: Flow<UserSettings> = settingsRepository.userSettings
    var offset: Input = Input(0f, 0f)

    init {
        viewModelScope.launch {
            controls.getInputReadings().collectLatest { value ->
                offset = value
            }
        }
    }

    fun saveOffset() {
        viewModelScope.launch {
            settingsRepository.setXOffset(offset.x)
            settingsRepository.setYOffset(offset.y)
        }
    }

    fun clearOffset() {
        viewModelScope.launch {
            settingsRepository.setXOffset(0f)
            settingsRepository.setYOffset(0f)
        }
    }

    fun changeXOffset(value: Float) {
        viewModelScope.launch {
            settingsRepository.setXOffset(value)
        }
    }

    fun changeYOffset(value: Float) {
        viewModelScope.launch {
            settingsRepository.setYOffset(value)
        }
    }


    fun changeSensitivity(value: Float) {
        viewModelScope.launch {
            settingsRepository.setSensitivity(value)
        }
    }

    fun resetSensitivity() {
        viewModelScope.launch {
            settingsRepository.setSensitivity(1f)
        }
    }

    fun changeCrosshairSize(value: Float) {
        viewModelScope.launch {
            settingsRepository.setCrosshairSize(value)
        }
    }

    fun resetCrosshairSize() {
        viewModelScope.launch {
            settingsRepository.setCrosshairSize(1f)
        }
    }

    fun changeBackgroundColor(value: Color) {
        viewModelScope.launch {
            settingsRepository.setBackgroundColor(value)
        }
    }

    fun changeTargetColor(value: Color) {
        viewModelScope.launch {
            settingsRepository.setTargetColor(value)
        }
    }

    fun changeCrosshairColor(value: Color) {
        viewModelScope.launch {
            settingsRepository.setCrosshairColor(value)
        }
    }
}