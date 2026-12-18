package com.example;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class CircleAreaTest {

    @Test
    void testCalculateAreaPositiveRadius() {
        double result = CircleArea.calculateArea(5.0);
        assertEquals(78.5398, result, 0.001);
    }

    @Test
    void testCalculateAreaZeroRadius() {
        assertEquals(0.0, CircleArea.calculateArea(0.0), 0.001);
    }

    @Test
    void testCalculateAreaNegativeRadius() {
        assertThrows(IllegalArgumentException.class, () -> {
            CircleArea.calculateArea(-3.0);
        });
    }
}
