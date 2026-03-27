package hu.bme.aut.android.gyrolab.data.settings.repository

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.longPreferencesKey
import hu.bme.aut.android.gyrolab.data.settings.UserSettings
import jakarta.inject.Inject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map


class DataStoreSettingsRepository @Inject constructor(
    private val dataStore: DataStore<Preferences>
) : ISettingsRepository {
    companion object {
        private val X_OFFSET = floatPreferencesKey("x_offset")
        private val Y_OFFSET = floatPreferencesKey("y_offset")
        private val SENSITIVITY = floatPreferencesKey("sensitivity")

        private val CROSSHAIR_SIZE = floatPreferencesKey("crosshair_size")

        private val BACKGROUND_COLOR = longPreferencesKey("background_color")
        private val TARGET_COLOR = longPreferencesKey("target_color")
        private val CROSSHAIR_COLOR = longPreferencesKey("crosshair_color")
    }

    override val userSettings: Flow<UserSettings> = dataStore.data.map { preferences ->
        UserSettings(
            xOffset = preferences[X_OFFSET] ?: 0f,
            yOffset = preferences[Y_OFFSET] ?: 0f,
            sensitivity = preferences[SENSITIVITY] ?: 1f,
            crosshairSize = preferences[CROSSHAIR_SIZE] ?: 1f,
            backgroundColor = Color(preferences[BACKGROUND_COLOR] ?: 0xFF282A36),
            targetColor = Color(preferences[TARGET_COLOR] ?: 0xFFBD93F9),
            crosshairColor = Color(preferences[CROSSHAIR_COLOR] ?: 0xFFF8F8F2),
        )
    }

    override suspend fun setUserSettings(userSettings: UserSettings) {
        dataStore.edit { preferences ->
            preferences[X_OFFSET] = userSettings.xOffset
            preferences[Y_OFFSET] = userSettings.yOffset
            preferences[SENSITIVITY] = userSettings.sensitivity
            preferences[CROSSHAIR_SIZE] = userSettings.crosshairSize
            preferences[BACKGROUND_COLOR] = userSettings.backgroundColor.toArgb().toLong()
            preferences[TARGET_COLOR] = userSettings.targetColor.toArgb().toLong()
            preferences[CROSSHAIR_COLOR] = userSettings.crosshairColor.toArgb().toLong()
        }
    }

    override suspend fun setXOffset(xOffset: Float) {
        dataStore.edit { preferences ->
            preferences[X_OFFSET] = xOffset
        }
    }

    override suspend fun setYOffset(yOffset: Float) {
        dataStore.edit { preferences ->
            preferences[Y_OFFSET] = yOffset
        }
    }

    override suspend fun setSensitivity(sensitivity: Float) {
        dataStore.edit { preferences ->
            preferences[SENSITIVITY] = sensitivity
        }
    }

    override suspend fun setCrosshairSize(crosshairSize: Float) {
        dataStore.edit { preferences ->
            preferences[CROSSHAIR_SIZE] = crosshairSize
        }
    }

    override suspend fun setBackgroundColor(backgroundColor: Color) {
        dataStore.edit { preferences ->
            preferences[BACKGROUND_COLOR] = backgroundColor.toArgb().toLong()
        }
    }

    override suspend fun setTargetColor(targetColor: Color) {
        dataStore.edit { preferences ->
            preferences[TARGET_COLOR] = targetColor.toArgb().toLong()
        }
    }

    override suspend fun setCrosshairColor(crosshairColor: Color) {
        dataStore.edit { preferences ->
            preferences[CROSSHAIR_COLOR] = crosshairColor.toArgb().toLong()
        }
    }
}