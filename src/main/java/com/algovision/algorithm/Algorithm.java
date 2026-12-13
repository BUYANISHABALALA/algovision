package com.algovision.algorithm;

import java.util.List;
import com.algovision.model.Step;

public interface Algorithm {
    
    /**
     * Sorts the given array and returns the sequence of operations performed.
     * <p>
     * The input array is <b>not</b> modified. 
     * The returned list of steps is in chronological order (the order they happened).
     *
     * @param array the array to be sorted
     * @return a chronological list of steps representing the sort
     */
    List<Step> sort(int[] array);

}