package hu.bme.aut.android.gyrolab.data.settings.repository

import androidx.compose.ui.graphics.Color
import hu.bme.aut.android.gyrolab.data.settings.UserSettings
import kotlinx.coroutines.flow.Flow

interface ISettingsRepository {
    val userSettings: Flow<UserSettings>
    suspend fun setUserSettings(userSettings: UserSettings)
    suspend fun setXOffset(xOffset: Float)
    suspend fun setYOffset(yOffset: Float)
    suspend fun setSensitivity(sensitivity: Float)
    suspend fun setCrosshairSize(crosshairSize: Float)
    suspend fun setBackgroundColor(backgroundColor: Color)
    suspend fun setTargetColor(targetColor: Color)
    suspend fun setCrosshairColor(crosshairColor: Color)
}