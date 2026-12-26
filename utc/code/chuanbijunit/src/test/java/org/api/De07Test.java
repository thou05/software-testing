package org.api;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class De07Test {
    private final De07 calculator = new De07();

    @Test
    void test01() {
        assertEquals(5, calculator.gcd(0, 5));
    }

    @Test
    void test02() {
        assertEquals(5, calculator.gcd(5, 0));
    }

    @Test
    void test03() {
        assertEquals(4, calculator.gcd(8, 4));
    }

    @Test
    void test04() {
        assertEquals(4, calculator.gcd(4, 16));
    }

    @Test
    void test05() {
        assertEquals(5, calculator.gcd(5, 5));
    }



}