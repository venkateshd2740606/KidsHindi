package com.kidshindi.di

import com.kidshindi.data.repository.ChallengeRepositoryImpl
import com.kidshindi.data.repository.GameRepositoryImpl
import com.kidshindi.data.repository.PreferencesRepositoryImpl
import com.kidshindi.data.repository.ProgressionRepositoryImpl
import com.kidshindi.domain.repository.ChallengeRepository
import com.kidshindi.domain.repository.GameRepository
import com.kidshindi.domain.repository.PreferencesRepository
import com.kidshindi.domain.repository.ProgressionRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds @Singleton abstract fun bindGameRepository(impl: GameRepositoryImpl): GameRepository
    @Binds @Singleton abstract fun bindChallengeRepository(impl: ChallengeRepositoryImpl): ChallengeRepository
    @Binds @Singleton abstract fun bindProgressionRepository(impl: ProgressionRepositoryImpl): ProgressionRepository
    @Binds @Singleton abstract fun bindPreferencesRepository(impl: PreferencesRepositoryImpl): PreferencesRepository
}
