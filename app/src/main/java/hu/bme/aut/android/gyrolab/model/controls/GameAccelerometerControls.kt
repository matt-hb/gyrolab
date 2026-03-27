package hu.bme.aut.android.gyrolab.model.controls

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import dagger.hilt.android.qualifiers.ApplicationContext
import jakarta.inject.Inject
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow

class GameAccelerometerControls @Inject constructor(
    @ApplicationContext private val context: Context
) : IGameControls {
    private val sensorManager = context.getSystemService(Context.SENSOR_SERVICE) as SensorManager
    private val accelSensor = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)

    override fun getInputReadings(): Flow<Input> = callbackFlow {
        val listener: SensorEventListener = object : SensorEventListener {
            override fun onSensorChanged(event: SensorEvent?) {
                if (event == null || event.sensor != accelSensor) return
                val gravityX = event.values[0]
                val gravityY = event.values[1]

                val inputX = (gravityX / 10f)
                val inputY = (gravityY / 10f) / 0.7f

                trySend(Input(inputY, inputX))
            }

            override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {
                return
            }
        }

        sensorManager.registerListener(
            listener, accelSensor, SensorManager.SENSOR_DELAY_GAME
        )
        awaitClose {
            sensorManager.unregisterListener(listener)
        }
    }
}