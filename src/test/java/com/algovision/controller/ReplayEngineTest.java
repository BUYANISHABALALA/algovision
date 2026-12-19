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
}