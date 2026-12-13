package com.algovision.algorithm;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import com.algovision.model.Step;
import com.algovision.model.StepType;

public class BubbleSortTest {

    private int[] replay(int[] original, List<Step> steps) {
        int[] copy = original.clone();
        for (Step step : steps) {
            if (step.type() == StepType.SWAP) {
                int temp = copy[step.a()];
                copy[step.a()] = copy[step.b()];
                copy[step.b()] = temp;
            }
        }
        return copy;
    }

    @Test
    public void replayingTheStepsSortsTheArray() {
        int[] original = { 3, 1, 2 };
        
        // Changed from original.clone() to original to catch mutation bugs
        List<Step> steps = new BubbleSort().sort(original);
        int[] result = replay(original, steps);

        assertArrayEquals(new int[] { 1, 2, 3 }, result);
    }

    @Test
    public void originalArrayIsNotMutated() {
        int[] original = { 3, 1, 2 };
        new BubbleSort().sort(original);
        
        // Verify the original array is untouched
        assertArrayEquals(new int[] { 3, 1, 2 }, original);
    }

    @Test
    public void exactStepListForThreeElements() {
        int[] input = { 3, 1, 2 };
        List<Step> steps = new BubbleSort().sort(input);

        List<Step> expected = List.of(
            Step.passStart(1),
            Step.compare(0, 1),
            Step.swap(0, 1),
            Step.compare(1, 2),
            Step.swap(1, 2),
            Step.markSorted(2),
            Step.passStart(2),
            Step.compare(0, 1),
            Step.markSorted(1),
            Step.markSorted(0)
        );

        assertEquals(expected, steps);
    }

    @Test
    public void alreadySortedExitsEarly() {
        int[] input = { 1, 2, 3 };
        List<Step> steps = new BubbleSort().sort(input);
        
        // Should be exactly 6 steps (early exit after first pass)
        assertEquals(6, steps.size());
    }

    @Test
    public void singleElementArray() {
        int[] input = { 5 };
        List<Step> steps = new BubbleSort().sort(input);
        
        // The fix ensures this marks index 0
        assertEquals(List.of(Step.markSorted(0)), steps);
    }

    @Test
    public void emptyArray() {
        int[] input = {};
        List<Step> steps = new BubbleSort().sort(input);
        
        // Should produce no steps
        assertTrue(steps.isEmpty());
    }

    @Test
    public void duplicates() {
        int[] input = { 2, 1, 2 };
        List<Step> steps = new BubbleSort().sort(input);
        assertArrayEquals(new int[] { 1, 2, 2 }, replay(input, steps));
    }

    @Test
    public void negatives() {
        int[] input = { 0, -5, 3, -1 };
        List<Step> steps = new BubbleSort().sort(input);
        assertArrayEquals(new int[] { -5, -1, 0, 3 }, replay(input, steps));
    }

    @Test
    public void reversedArray() {
        int[] input = { 4, 3, 2, 1 };
        List<Step> steps = new BubbleSort().sort(input);
        assertArrayEquals(new int[] { 1, 2, 3, 4 }, replay(input, steps));
    }
}