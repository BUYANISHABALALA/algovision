package com.algovision.model;


import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
public class StepTest {
    @Test
    public void swapping(){
       Step step = Step.swap(3, 5);

        assertEquals(StepType.SWAP, step.type());
        assertEquals(3, step.a());
        assertEquals(5, step.b());
       
    }
}

