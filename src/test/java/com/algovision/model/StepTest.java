package com.algovision.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

public class StepTest {
    @Test
    public void swapping() {
        Step step = Step.swap(3, 5);

        assertEquals(StepType.SWAP, step.type());
        assertEquals(3, step.a());
        assertEquals(5, step.b());

    }

    @Test
    public void compareStoresItsTwoPositions() {
        Step step = Step.compare(1, 2);

        assertEquals(StepType.COMPARE, step.type());
        assertEquals(1, step.a());
        assertEquals(2, step.b());
    }

    @Test
    public void markSortedStoresItsIndex() {
        Step step = Step.markSorted(4);

        assertEquals(StepType.MARK_SORTED, step.type());
        assertEquals(4, step.a());
        assertEquals(Step.UNUSED_B, step.b());
    }

    @Test
    public void overwriteStoresItsIndexAndValue() {
        Step step = Step.overwrite(2, 9);

        assertEquals(StepType.OVERWRITE, step.type());
        assertEquals(2, step.a());
        assertEquals(9, step.b());
    }

    @Test
    public void passStartStoresItsNumber() {
        Step step = Step.passStart(2);

        assertEquals(StepType.PASS_START, step.type());
        assertEquals(2, step.a());
        assertEquals(Step.UNUSED_B, step.b());
    }

    @Test
    public void pivotStoresItsIndex() {
        Step step = Step.pivot(3);

        assertEquals(StepType.PIVOT, step.type());
        assertEquals(3, step.a());
        assertEquals(Step.UNUSED_B, step.b());
    }

    @Test
    public void twoIdenticalStepsAreEqual() {
        Step first = Step.swap(3, 5);
        Step second = Step.swap(3, 5);

        assertEquals(first, second);
    }

    @Test
    public void twoDifferentStepsAreNotEqual() {
        Step first = Step.swap(3, 5);
        Step second = Step.swap(5, 3);

        assertNotEquals(first, second);
    }
}