package hu.bme.aut.android.gyrolab.model.controls

import kotlinx.coroutines.flow.Flow

interface IGameControls {
    fun getInputReadings(): Flow<Input>
}