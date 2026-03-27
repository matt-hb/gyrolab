package hu.bme.aut.android.gyrolab.data.score.di

import android.content.Context
import androidx.room.Room
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import hu.bme.aut.android.gyrolab.data.score.ScoreDatabase
import hu.bme.aut.android.gyrolab.data.score.dao.ScoreDao
import jakarta.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideScoreDatabase(@ApplicationContext context: Context): ScoreDatabase {
        return Room.databaseBuilder(
            context,
            ScoreDatabase::class.java,
            "score_database"
        ).fallbackToDestructiveMigration(false).build()
    }

    @Provides
    @Singleton
    fun provideScoreDao(scoreDatabase: ScoreDatabase): ScoreDao {
        return scoreDatabase.scoreDao
    }

}