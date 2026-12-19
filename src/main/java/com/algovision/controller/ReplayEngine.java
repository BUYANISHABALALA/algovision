package com.algovision.controller;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import com.algovision.model.Step;
import com.algovision.model.StepType;

/**
 * Decision 1: Before any step has been applied, `getCurrentStep()` will return
 * Optional.empty().
 * I chose Optional<Step> over null because it forces the UI to explicitly check
 * if a step exists,
 * avoiding a NullPointerException if the renderer tries to highlight a step
 * before the user hits play.
 * 
 * Decision 2: If a step is applied when none are left, the engine will throw an
 * IllegalStateException.
 * The timer should stop itself before this happens, but if it doesn't, a loud
 * crash is better than
 * silently failing or wrapping around to step 0 and confusing the user.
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

    public Optional<Step> getCurrentStep() {
        // Decision 1: If no steps applied yet, return empty.
        if (nextIndex == 0) {
            return Optional.empty();
        }
        // Otherwise, return the step we just applied (nextIndex - 1)
        return Optional.of(steps.get(nextIndex - 1));
    }

    public void applyNextStep() {
        // Decision 2: Throw if someone tries to apply a step when none are left.
        if (!hasNext()) {
            throw new IllegalStateException("No more steps to apply");
        }

        Step step = steps.get(nextIndex);

        // Apply the step to the working array or sorted-positions record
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