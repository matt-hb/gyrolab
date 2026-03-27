package hu.bme.aut.android.gyrolab.ui.screens.menu

import android.content.Context
import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import hu.bme.aut.android.gyrolab.model.controls.IGameControls
import hu.bme.aut.android.gyrolab.model.controls.Input
import jakarta.inject.Inject

@HiltViewModel
class MenuScreenViewModel @Inject constructor(
    @ApplicationContext private val context: Context,
    tilt: IGameControls,
) : ViewModel() {
    val tiltReadings = tilt.getInputReadings()
    var lastReadings = Input(0f, 0f)
    val smoothing = 0.9f
}