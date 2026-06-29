package com.kidshindi.domain.repository

import com.kidshindi.domain.model.Achievement
import com.kidshindi.domain.model.ChallengeRecord
import com.kidshindi.domain.model.ChallengeType
import com.kidshindi.domain.model.KidsHindiGame
import com.kidshindi.domain.model.KidsHindiLevel
import com.kidshindi.domain.model.Difficulty
import com.kidshindi.domain.model.EconomyState
import com.kidshindi.domain.model.PuzzleProfile
import com.kidshindi.domain.model.UserStats
import kotlinx.coroutines.flow.Flow

interface GameRepository {
    suspend fun createNewGame(difficulty: Difficulty, levelNumber: Int): KidsHindiGame
    suspend fun createGameFromSeed(seed: Long, levelNumber: Int, difficulty: Difficulty): KidsHindiGame
    suspend fun createTutorialGame(tutorialIndex: Int): KidsHindiGame?
    suspend fun createEndlessGame(wave: Int): KidsHindiGame
    suspend fun saveGame(game: KidsHindiGame): Long
    suspend fun getGame(gameId: Long): KidsHindiGame?
    suspend fun getInProgressGame(): KidsHindiGame?
    fun observeInProgressGame(): Flow<KidsHindiGame?>
    suspend fun completeGame(game: KidsHindiGame): KidsHindiGame
    suspend fun abandonGame(gameId: Long)
    suspend fun getLevel(seed: Long, levelNumber: Int, difficulty: Difficulty): KidsHindiLevel
}

interface ChallengeRepository {
    suspend fun getChallenge(type: ChallengeType, key: String): ChallengeRecord?
    suspend fun createChallenge(type: ChallengeType, key: String, difficulty: Difficulty): ChallengeRecord
    suspend fun resolveActiveChallenge(type: ChallengeType): ChallengeRecord
    fun observeActiveChallenge(type: ChallengeType): Flow<ChallengeRecord?>
    suspend fun completeChallenge(record: ChallengeRecord, timeSeconds: Long, moves: Int): ChallengeRecord
    fun observeChallengeHistory(type: ChallengeType): Flow<List<ChallengeRecord>>
    suspend fun getCurrentStreak(type: ChallengeType): Int
    suspend fun getChallengeGame(record: ChallengeRecord): KidsHindiGame
}

interface ProgressionRepository {
    fun observeStats(): Flow<UserStats>
    suspend fun getStats(): UserStats
    suspend fun updateStatsAfterGame(game: KidsHindiGame)
    suspend fun grantChallengeRewards(rewardCoins: Int, rewardXp: Int)
    fun observePuzzleProfile(): Flow<PuzzleProfile>
    suspend fun getPuzzleProfile(): PuzzleProfile
    fun observeAchievements(): Flow<List<Achievement>>
    suspend fun checkAndUnlockAchievements(
        game: KidsHindiGame,
        sameDevicePlayed: Boolean = false
    ): List<Achievement>
    fun observeEconomy(): Flow<EconomyState>
    suspend fun getEconomy(): EconomyState
    suspend fun spendCoins(amount: Int): Boolean
    suspend fun earnCoins(amount: Int)
    suspend fun unlockTheme(themeId: String): Boolean
}

interface PreferencesRepository {
    fun getUserPreferences(): Flow<com.kidshindi.domain.model.UserPreferences>
    suspend fun updatePreferences(transform: (com.kidshindi.domain.model.UserPreferences) -> com.kidshindi.domain.model.UserPreferences)
    suspend fun getCampaignLevel(difficulty: Difficulty): Int
    suspend fun advanceCampaignLevel(difficulty: Difficulty): Int
}
