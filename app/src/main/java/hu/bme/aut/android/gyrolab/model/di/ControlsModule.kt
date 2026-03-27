package hu.bme.aut.android.gyrolab.model.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import hu.bme.aut.android.gyrolab.model.controls.GameAccelerometerControls
import hu.bme.aut.android.gyrolab.model.controls.IGameControls
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class ControlsModule {

    @Binds
    @Singleton
    abstract fun bindControls(
        gameRotationVectorControls: GameAccelerometerControls
    ): IGameControls
}