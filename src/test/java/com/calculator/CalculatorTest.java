package com.calculator;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {
    private final Calculator calculator = new Calculator();

    @Test
    void addsNumbers() {
        assertEquals(10, calculator.add(4, 6));
    }

    @Test
    void subtractsNumbers() {
        assertEquals(2, calculator.subtract(6, 4));
    }

    @Test
    void multipliesNumbers() {
        assertEquals(24, calculator.multiply(4, 6));
    }

    @Test
    void dividesNumbers() {
        assertEquals(2.5, calculator.divide(5, 2));
    }

    @Test
    void divisionByZeroIsRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> calculator.divide(5, 0));
    }
}
