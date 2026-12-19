package com.algovision.controller;

import com.algovision.algorithm.BubbleSort;
import com.algovision.model.Step;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ReplayEngineTest {
    @Test
    public void freshEngineReportsOriginalArray() {
        int[] original = { 3, 1, 2 };
        List<Step> steps = new BubbleSort().sort(original.clone());

        ReplayEngine engine = new ReplayEngine(original, steps);

        assertArrayEquals(new int[] { 3, 1, 2 }, engine.getCurrentArray());
    }

    @Test
    public void hasNextIsTrueBeforeAnyStepsAreApplied() {
        int[] original = { 3, 1, 2 };
        List<Step> steps = new BubbleSort().sort(original.clone());

        ReplayEngine engine = new ReplayEngine(original, steps);

        assertTrue(engine.hasNext());
    }

    @Test
    public void applyingAllStepsSortsTheArray() {
        int[] original = { 3, 1, 2 };
        List<Step> steps = new BubbleSort().sort(original.clone());

        ReplayEngine engine = new ReplayEngine(original, steps);

        // Keep applying steps until there are none left
        while (engine.hasNext()) {
            engine.applyNextStep();
        }

        assertArrayEquals(new int[] { 1, 2, 3 }, engine.getCurrentArray());
    }

    @Test
    public void currentStepIsEmptyBeforeAnyStepIsApplied() {
        int[] original = { 3, 1, 2 };
        List<Step> steps = new BubbleSort().sort(original.clone());

        ReplayEngine engine = new ReplayEngine(original, steps);

        assertEquals(Optional.empty(), engine.getCurrentStep());
    }

    @Test
    public void applyingStepWhenNoneAreLeftThrows() {
        int[] original = { 3, 1, 2 };
        List<Step> steps = new BubbleSort().sort(original.clone());

        ReplayEngine engine = new ReplayEngine(original, steps);

        while (engine.hasNext()) {
            engine.applyNextStep();
        }

        assertThrows(IllegalStateException.class, engine::applyNextStep);
    }

    @Test
    public void sortedPositionsAreRecordedDuringReplay() {
        int[] original = { 3, 1, 2 };
        List<Step> steps = new BubbleSort().sort(original.clone());
        ReplayEngine engine = new ReplayEngine(original, steps);

        // Pass 1 ends at step 6 with MARK_SORTED(2)
        for (int i = 0; i < 6; i++) {
            engine.applyNextStep();
        }
        assertEquals(Set.of(2), engine.getSortedPositions());

        // Finish the replay
        while (engine.hasNext()) {
            engine.applyNextStep();
        }
        assertEquals(Set.of(0, 1, 2), engine.getSortedPositions());
    }

    @Test
    public void resetRestoresArrayAndClearsProgress() {
        int[] original = { 3, 1, 2 };
        List<Step> steps = new BubbleSort().sort(original.clone());

        ReplayEngine engine = new ReplayEngine(original, steps);

        while (engine.hasNext()) {
            engine.applyNextStep();
        }

        engine.reset();

        assertArrayEquals(new int[] { 3, 1, 2 }, engine.getCurrentArray());
        assertTrue(engine.hasNext());
        assertFalse(engine.getCurrentStep().isPresent());
        assertEquals(Set.of(), engine.getSortedPositions());
    }

    @Test
    public void currentStepEqualsFirstStepAfterOneApply() {
        int[] original = { 3, 1, 2 };
        List<Step> steps = new BubbleSort().sort(original.clone());
        ReplayEngine engine = new ReplayEngine(original, steps);

        engine.applyNextStep();

        assertEquals(Optional.of(steps.get(0)), engine.getCurrentStep());
    }

    @Test
    public void arrayAfterThreeStepsIsPartiallySorted() {
        int[] original = { 3, 1, 2 };
        List<Step> steps = new BubbleSort().sort(original.clone());
        ReplayEngine engine = new ReplayEngine(original, steps);

        engine.applyNextStep(); // 1: PASS_START
        engine.applyNextStep(); // 2: COMPARE(0,1)
        engine.applyNextStep(); // 3: SWAP(0,1)

        assertArrayEquals(new int[] { 1, 3, 2 }, engine.getCurrentArray());
    }

    @Test
    public void hasNextIsFalseAfterLastStep() {
        int[] original = { 3, 1, 2 };
        List<Step> steps = new BubbleSort().sort(original.clone());
        ReplayEngine engine = new ReplayEngine(original, steps);

        while (engine.hasNext()) {
            engine.applyNextStep();
        }

        assertFalse(engine.hasNext());
    }

        @Test
    public void engineIsInsulatedFromCallerMutations() {
        int[] original = { 3, 1, 2 };
        List<Step> steps = new BubbleSort().sort(original.clone());
        ReplayEngine engine = new ReplayEngine(original, steps);

        // 1. Mutate the input array after construction
        original[0] = 99;
        // 2. Mutate the input list after construction
        steps.clear();
        // 3. Mutate the array returned by getCurrentArray()
        int[] returned = engine.getCurrentArray();
        returned[0] = 88;

        // Engine state should still be untouched
        assertArrayEquals(new int[] { 3, 1, 2 }, engine.getCurrentArray());
        assertTrue(engine.hasNext());
        engine.applyNextStep();
        assertEquals(Optional.of(Step.passStart(1)), engine.getCurrentStep());

        // 4. reset() must restore from its own copy of the original array
        engine.reset();
        assertArrayEquals(new int[] { 3, 1, 2 }, engine.getCurrentArray());
    }

    @Test
    public void handWrittenOverwriteStepChangesOnePosition() {
        int[] original = { 3, 1, 2 };
        List<Step> steps = List.of(Step.overwrite(1, 9));
        ReplayEngine engine = new ReplayEngine(original, steps);

        engine.applyNextStep();

        assertArrayEquals(new int[] { 3, 9, 2 }, engine.getCurrentArray());
    }

    @Test
    public void handWrittenSwapStepSwapsTwoPositions() {
        int[] original = { 3, 1, 2 };
        List<Step> steps = List.of(Step.swap(0, 2));
        ReplayEngine engine = new ReplayEngine(original, steps);

        engine.applyNextStep();

        assertArrayEquals(new int[] { 2, 1, 3 }, engine.getCurrentArray());
    }

    @Test
    public void handWrittenMarkSortedStepTracksPositionWithoutChangingArray() {
        int[] original = { 3, 1, 2 };
        List<Step> steps = List.of(Step.markSorted(1));
        ReplayEngine engine = new ReplayEngine(original, steps);

        engine.applyNextStep();

        assertArrayEquals(new int[] { 3, 1, 2 }, engine.getCurrentArray());
        assertEquals(Set.of(1), engine.getSortedPositions());
    }

    @Test
    public void handWrittenCompareStepChangesNothing() {
        int[] original = { 3, 1, 2 };
        List<Step> steps = List.of(Step.compare(0, 1));
        ReplayEngine engine = new ReplayEngine(original, steps);

        engine.applyNextStep();

        assertArrayEquals(new int[] { 3, 1, 2 }, engine.getCurrentArray());
        assertEquals(Set.of(), engine.getSortedPositions());
    }

}