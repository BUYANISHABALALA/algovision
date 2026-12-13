package com.algovision.model;

public record Step(StepType type, int a, int b) {

    /** Swap the two positions a and b. */
    public static Step swap(int i, int j) {
        return new Step(StepType.SWAP, i, j);
    }

    /** Compare the two positions a and b. */
    public static Step compare(int i, int j) {
        return new Step(StepType.COMPARE, i, j);
    }

    /** Mark index a as sorted. b is a sentinel (0, unused). */
    public static Step markSorted(int i) {
        return new Step(StepType.MARK_SORTED, i, 0);
    }

    /** Overwrite index a with value b. */
    public static Step overwrite(int i, int value) {
        return new Step(StepType.OVERWRITE, i, value);
    }

    /** Start pass number a. b is a sentinel (0, unused). */
    public static Step passStart(int number) {
        return new Step(StepType.PASS_START, number, 0);
    }

    /** Set pivot at index a. b is a sentinel (0, unused). */
    public static Step pivot(int i) {
        return new Step(StepType.PIVOT, i, 0);
    }
}