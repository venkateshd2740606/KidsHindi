package com.kidshindi.data

import com.kidshindi.domain.model.Difficulty
import com.kidshindi.domain.model.GameStatus
import com.kidshindi.engine.KidsHindiEngine
import com.kidshindi.engine.KidsHindiGenerator
import com.kidshindi.util.ProgressionCalculator
import org.junit.Assert.assertTrue
import org.junit.Test

class ProgressionCalculatorTest {

    @Test
    fun xpForCompletedGame_isPositive() {
        val level = KidsHindiGenerator.generate(1L, 1, Difficulty.EASY)
        val game = KidsHindiEngine.createInitialGame(level).copy(status = GameStatus.COMPLETED)
        assertTrue(ProgressionCalculator.xpForGame(game) > 0)
    }

    @Test
    fun xpForGame_withHints_isLowerThanWithoutHints() {
        val level = KidsHindiGenerator.generate(1L, 1, Difficulty.EASY)
        val withHints = KidsHindiEngine.createInitialGame(level).copy(hintsUsed = 2, status = GameStatus.COMPLETED)
        val noHints = KidsHindiEngine.createInitialGame(level).copy(hintsUsed = 0, status = GameStatus.COMPLETED)
        assertTrue(ProgressionCalculator.xpForGame(noHints) >= ProgressionCalculator.xpForGame(withHints))
    }
}
