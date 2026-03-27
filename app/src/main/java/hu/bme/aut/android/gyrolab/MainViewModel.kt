package hu.bme.aut.android.gyrolab

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import hu.bme.aut.android.gyrolab.data.settings.repository.ISettingsRepository
import jakarta.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    val settings: ISettingsRepository
) : ViewModel()