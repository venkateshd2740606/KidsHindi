package com.kidshindi.engine

import com.kidshindi.domain.model.Difficulty
import org.junit.Assert.*
import org.junit.Test

class KidsHindiEngineTest {

    @Test fun tutorialLevel_isValid() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        assertTrue(KidsHindiEngine.validateLevel(level))
    }

    @Test fun nextStep_advancesFromLearnToTrace() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        var game = KidsHindiEngine.createInitialGame(level)
        assertEquals(0, game.currentStepIndex)
        game = KidsHindiEngine.nextStep(game)
        assertEquals(1, game.currentStepIndex)
    }

    @Test fun completeTrace_allowsNextStep() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        var game = KidsHindiEngine.createInitialGame(level)
        game = KidsHindiEngine.nextStep(game)
        game = KidsHindiEngine.completeTrace(game)
        assertTrue(game.traceCompleted)
        assertTrue(KidsHindiEngine.canNextStep(game))
    }

    @Test fun selectQuizAnswer_correctCompletesLevel() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        var game = KidsHindiEngine.createInitialGame(level)
        game = KidsHindiEngine.nextStep(game)
        game = KidsHindiEngine.completeTrace(game)
        game = KidsHindiEngine.nextStep(game)
        game = KidsHindiEngine.selectQuizAnswer(game, level.quizCorrectIndex)
        assertTrue(game.isCompleted)
        assertEquals(1, game.score)
    }

    @Test fun addTracePoint_autoCompletesWhenEnoughPointsNearOutline() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        var game = KidsHindiEngine.createInitialGame(level)
        game = KidsHindiEngine.nextStep(game)
        repeat(KidsHindiEngine.TRACE_MIN_POINTS) { game = KidsHindiEngine.addTracePoint(game, 0.5f, 0.5f) }
        assertTrue(game.traceCompleted)
    }

    @Test fun generatedLevel_isValid() {
        val level = KidsHindiGenerator.generate(12345L, 1, Difficulty.EASY)
        assertTrue(KidsHindiEngine.validateLevel(level))
    }

    @Test fun generator_sameSeed_producesSameQuizOptions() {
        val a = KidsHindiGenerator.generate(999L, 5, Difficulty.MEDIUM)
        val b = KidsHindiGenerator.generate(999L, 5, Difficulty.MEDIUM)
        assertEquals(a.quizOptions, b.quizOptions)
        assertEquals(a.letterIndex, b.letterIndex)
    }

    @Test fun applyHint_eliminatesWrongOption() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        var game = KidsHindiEngine.createInitialGame(level)
        game = KidsHindiEngine.nextStep(game)
        game = KidsHindiEngine.completeTrace(game)
        game = KidsHindiEngine.nextStep(game)
        assertTrue(KidsHindiEngine.canApplyHint(game))
        val hinted = KidsHindiEngine.applyHint(game)
        assertTrue(hinted.eliminatedQuizOptions.isNotEmpty())
        assertFalse(hinted.eliminatedQuizOptions.contains(level.quizCorrectIndex))
    }
}
