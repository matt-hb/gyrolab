package hu.bme.aut.android.gyrolab.data.settings

import androidx.compose.ui.graphics.Color

data class UserSettings(
    // controls
    var xOffset: Float = 0f,
    var yOffset: Float = 0f,
    var sensitivity: Float = 1f,

    // visual
    var crosshairSize: Float = 1f,

    // theme
    var backgroundColor: Color = Color(0xFF282A36),
    var targetColor: Color = Color(0xFFBD93F9),
    var crosshairColor: Color = Color(0xFFF8F8F2),
)