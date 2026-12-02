package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class CalculatorTest {

    @Test
    void add_twoPositive_integersReturns_sum() {
        Calculator c = new Calculator();
        int result = c.add(100, 2);

        // now we should assert it.
        assertEquals(102, result, "100 + 2 = 102");
    }

    @Test
    void substract_twoNumbers() {
        Calculator c = new Calculator();
        int result = c.substract(1, 1);

        assertEquals(0, result, "1 - 1 = 0");
    }

    @Test
    void multiply_twoNumbers() {
        Calculator c = new Calculator();
        int result = c.multiply(2, 3);

        assertEquals(6, result, "2 * 3 = 6");
    }

    @Test
    void devide_twoNumbers() {
        Calculator c = new Calculator();
        int result = c.devide(6,3);

        assertEquals(2, result, "6 / 3 = 2");
    }
}
