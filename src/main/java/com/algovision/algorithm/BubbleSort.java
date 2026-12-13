package com.algovision.algorithm;

import java.util.List;
import java.util.ArrayList;
import com.algovision.model.Step;

public class BubbleSort implements Algorithm {

    @Override
    public List<Step> sort(int[] array) {
        int[] working = array.clone();
        List<Step> steps = new ArrayList<>();

        int n = working.length;
        // Start at n because before any passes, nothing is marked yet.
        int firstUnmarked = n;

        for (int pass = 1; pass < n; pass++) {
            steps.add(Step.passStart(pass));
            boolean swapped = false;

            for (int j = 0; j < n - pass; j++) {
                steps.add(Step.compare(j, j + 1));

                if (working[j] > working[j + 1]) {
                    int temp = working[j];
                    working[j] = working[j + 1];
                    working[j + 1] = temp;

                    steps.add(Step.swap(j, j + 1));
                    swapped = true;
                }
            }

            firstUnmarked = n - pass;
            steps.add(Step.markSorted(firstUnmarked));

            if (!swapped) {
                break;
            }
        }

        // Mark every position not yet marked (the front of the array)
        for (int i = 0; i < firstUnmarked; i++) {
            steps.add(Step.markSorted(i));
        }

        return steps;
    }
}