package com.example.journey;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalculatorTest {

    @Test
    void addingTwoPositiveNumbersReturnsTheirSum(){
        Calculator calculator = new Calculator();
        assertEquals(5, calculator.add(2, 3));
    }

    @Test
    void addingPositiveAndNegativeNumberReturnsTheirSum(){
        Calculator calculator = new Calculator();
        assertEquals(1, calculator.add(-1, 1));
    }

    @Test
    void subtractingSmallerNumbersFromLargerNumbersReturnsPositiverDifference(){
        Calculator calculator = new Calculator();
        assertEquals(7, calculator.subtract(10, 3));
    }
}
