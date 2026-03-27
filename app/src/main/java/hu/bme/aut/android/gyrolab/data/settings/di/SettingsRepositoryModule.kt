package hu.bme.aut.android.gyrolab.data.settings.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import hu.bme.aut.android.gyrolab.data.settings.repository.DataStoreSettingsRepository
import hu.bme.aut.android.gyrolab.data.settings.repository.ISettingsRepository
import jakarta.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class SettingsRepositoryModule {

    @Binds
    @Singleton
    abstract fun bindSettingsRepository(
        settingsRepository: DataStoreSettingsRepository
    ): ISettingsRepository

}