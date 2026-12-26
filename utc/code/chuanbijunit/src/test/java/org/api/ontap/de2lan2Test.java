
package org.api.ontap;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class de2lan2Test {

    private final de2lan2 calculator = new de2lan2();
    private static final double DELTA = 0.001;

    @Test
    void testNullArray() {
        assertEquals(-1.0,
                calculator.calculateElectricityBill(null, 1), DELTA);
    }

    @Test
    void testNegativeKwh() {
        assertEquals(-2.0,
                calculator.calculateElectricityBill(
                        new double[]{-10}, 1), DELTA);
    }

    @Test
    void testEmptyArrayType1() {
        assertEquals(0.0,
                calculator.calculateElectricityBill(
                        new double[]{}, 1), DELTA);
    }

    @Test
    void testMinimumBillApplied() {
        assertEquals(50000.0,
                calculator.calculateElectricityBill(
                        new double[]{10}, 1), DELTA);
    }

    @Test
    void testHighUsageMonthType1() {
        assertEquals(750000.0,
                calculator.calculateElectricityBill(
                        new double[]{300}, 1), DELTA);
    }

    @Test
    void testTotalKwhGreaterThan500() {
        assertEquals(1503000.0,
                calculator.calculateElectricityBill(
                        new double[]{501}, 1), DELTA);
    }

    @Test
    void testTotalKwhNotGreaterThan500() {
        assertEquals(500000.0,
                calculator.calculateElectricityBill(
                        new double[]{200}, 1), DELTA);
    }

    @Test
    void testInvalidCustomerType() {
        assertEquals(-3.0,
                calculator.calculateElectricityBill(
                        new double[]{100}, 3), DELTA);
    }

    @Test
    void testType2DiscountApplied() {
        assertEquals(1700000.0,
                calculator.calculateElectricityBill(
                        new double[]{300, 300, 300}, 2), DELTA);
    }

    @Test
    void testType2WithoutDiscount() {
        assertEquals(600000.0,
                calculator.calculateElectricityBill(
                        new double[]{100, 100, 100}, 2), DELTA);
    }

    @Test
    void testZeroBillNotRaisedToMinimum() {
        assertEquals(0.0,
                calculator.calculateElectricityBill(
                        new double[]{}, 2), DELTA);
    }
}
