package com.algovision.algorithm;

import java.util.List;
import com.algovision.model.Step;

public interface Algorithm {
     /**
     * Takes an array to sort, records the operations, and returns the log of steps.
     */
    List<Step> sort(int[] array);
}