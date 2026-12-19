package com.algovision.controller;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import com.algovision.model.Step;
import com.algovision.model.StepType;

/**
 * Replays recorded steps one at a time while tracking the working array and
 * sorted positions.
 */
public class ReplayEngine {
    private final int[] original;
    private final int[] working;
    private final List<Step> steps;
    private final Set<Integer> sortedPositions = new HashSet<>();

    private int nextIndex;

    public ReplayEngine(int[] original, List<Step> steps) {
        this.original = original.clone();
        this.working = original.clone();
        this.steps = List.copyOf(steps);
        this.nextIndex = 0;
    }

    public int[] getCurrentArray() {
        return working.clone();
    }

    public Set<Integer> getSortedPositions() {
        return Set.copyOf(sortedPositions);
    }

    public boolean hasNext() {
        return nextIndex < steps.size();
    }

    /**
     * Returns empty until the first step is applied, so callers must handle the
     * no-step case.
     */
    public Optional<Step> getCurrentStep() {
        if (nextIndex == 0) {
            return Optional.empty();
        }
        return Optional.of(steps.get(nextIndex - 1));
    }

    /**
     * Throws IllegalStateException if no steps remain; failing loudly prevents
     * silent state corruption.
     */
    public void applyNextStep() {
        if (!hasNext()) {
            throw new IllegalStateException("No more steps to apply");
        }

        Step step = steps.get(nextIndex);

        if (step.type() == StepType.SWAP) {
            int temp = working[step.a()];
            working[step.a()] = working[step.b()];
            working[step.b()] = temp;
        } else if (step.type() == StepType.OVERWRITE) {
            working[step.a()] = step.b();
        } else if (step.type() == StepType.MARK_SORTED) {
            sortedPositions.add(step.a());
        }
        // COMPARE, PASS_START, PIVOT are ignored here because they don't change the
        // array

        nextIndex++;
    }

    public void reset() {
        System.arraycopy(original, 0, working, 0, original.length);
        sortedPositions.clear();
        nextIndex = 0;
    }
}