package hu.bme.aut.android.gyrolab.data.score.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import hu.bme.aut.android.gyrolab.data.score.repository.IHighScoreRepository
import hu.bme.aut.android.gyrolab.data.score.repository.RoomHighScoreRepository
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class HighScoreRepositoryModule {

    @Binds
    @Singleton
    abstract fun bindHighScoreRepository(
        highScoreRepository: RoomHighScoreRepository
    ): IHighScoreRepository

}