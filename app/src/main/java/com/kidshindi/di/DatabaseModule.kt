package com.kidshindi.di

import android.content.Context
import androidx.room.Room
import com.kidshindi.data.local.database.KidsHindiDatabase
import com.kidshindi.data.local.database.dao.AchievementDao
import com.kidshindi.data.local.database.dao.ChallengeDao
import com.kidshindi.data.local.database.dao.EconomyDao
import com.kidshindi.data.local.database.dao.GameDao
import com.kidshindi.data.local.database.dao.ProfileDao
import com.kidshindi.data.local.database.dao.StatsDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): KidsHindiDatabase =
        Room.databaseBuilder(context, KidsHindiDatabase::class.java, "kidshindi.db")
            .fallbackToDestructiveMigration()
            .build()

    @Provides fun provideGameDao(db: KidsHindiDatabase): GameDao = db.gameDao()
    @Provides fun provideStatsDao(db: KidsHindiDatabase): StatsDao = db.statsDao()
    @Provides fun provideAchievementDao(db: KidsHindiDatabase): AchievementDao = db.achievementDao()
    @Provides fun provideChallengeDao(db: KidsHindiDatabase): ChallengeDao = db.challengeDao()
    @Provides fun provideEconomyDao(db: KidsHindiDatabase): EconomyDao = db.economyDao()
    @Provides fun provideProfileDao(db: KidsHindiDatabase): ProfileDao = db.profileDao()
}
