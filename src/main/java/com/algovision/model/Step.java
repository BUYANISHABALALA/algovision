package com.algovision.model;

public record Step(StepType type, int a, int b) {

    /** Sentinel for b when a step has only one position. -1, since 0 is a valid index. */
    public static final int UNUSED_B = -1;

    /** Swap the two positions a and b. */
    public static Step swap(int i, int j) {
        return new Step(StepType.SWAP, i, j);
    }

    /** Compare the two positions a and b. */
    public static Step compare(int i, int j) {
        return new Step(StepType.COMPARE, i, j);
    }

    /** Mark index a as sorted. b is UNUSED_B. */
    public static Step markSorted(int i) {
        return new Step(StepType.MARK_SORTED, i, UNUSED_B);
    }

    /** Overwrite index a with value b. */
    public static Step overwrite(int i, int value) {
        return new Step(StepType.OVERWRITE, i, value);
    }

    /** Start pass number a. b is UNUSED_B. */
    public static Step passStart(int number) {
        return new Step(StepType.PASS_START, number, UNUSED_B);
    }

    /** Set pivot at index a. b is UNUSED_B. */
    public static Step pivot(int i) {
        return new Step(StepType.PIVOT, i, UNUSED_B);
    }
}