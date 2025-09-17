package com.example;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

public class CalculatorServiceTest {

    private final CalculatorService svc = new CalculatorService();

    @ParameterizedTest
    @DisplayName("Basic operations work")
    @CsvSource({
            "3, 2, +, 5",
            "3, 2, -, 1",
            "3, 2, *, 6",
            "8, 2, /, 4",
            "2, 8, ^, 256",
            "9, 4, %, 1",
    })
    void testOps(double a, double b, String op, double expected) {
        double res = svc.calculate(a, b, op);
        assertEquals(expected, res, 1e-9);
    }

    @Test
    void divisionByZero() {
        assertThrows(ArithmeticException.class, () -> svc.calculate(1, 0, "/"));
        assertThrows(ArithmeticException.class, () -> svc.calculate(1, 0, "%"));
    }

    @Test
    void unknownOperation() {
        assertThrows(IllegalArgumentException.class, () -> svc.calculate(1, 2, "foo"));
    }
}
