package com.example.demo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class AppTest {

    private final App app = new App();

    @Test
    void evaluatesEverySupportedOperation() {
        assertEquals("7", app.evaluate(3, "+", 4));
        assertEquals("-1", app.evaluate(3, "-", 4));
        assertEquals("12", app.evaluate(3, "*", 4));
        assertEquals("3", app.evaluate(12, "/", 4));
    }

    @Test
    void rejectsUnsupportedOperation() {
        assertThrows(IllegalArgumentException.class, () -> app.evaluate(3, "%", 4));
    }

    @Test
    void propagatesDivisionByZero() {
        assertThrows(IllegalArgumentException.class, () -> app.evaluate(3, "/", 0));
    }
}
