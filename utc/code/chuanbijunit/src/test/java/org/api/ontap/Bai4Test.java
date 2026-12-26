package org.api.ontap;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class Bai4Test {

    Bai4 test = new Bai4();

    // khởi tạo mảng c và gọi hàm cal cho gọn
    private int[] runCal(int[] a, int n, int[] b, int m) {
        int[] c = new int[n + m];
        Bai4.cal(a, n, b, m, c);
        return c;
    }

    @Test
    public void testTC01() {
        // TC01: a = [], n = 0, b = [], m = 0 => c = []
        int[] a = {};
        int[] b = {};
        int[] expected = {};
        assertArrayEquals(expected, runCal(a, 0, b, 0));
    }

    @Test
    public void testTC02() {
        // TC02: a = [], n = 0, b = [2], m = 1 => c = [2]
        int[] a = {};
        int[] b = {2};
        int[] expected = {2};
        assertArrayEquals(expected, runCal(a, 0, b, 1));
    }

    // TC03: Ghi chú "Ko xảy ra" (đường dẫn không khả thi) -> Bỏ qua

    @Test
    public void testTC04() {
        // TC04: a = [1, 2], n = 2, b = [2, 3], m = 2 => c = [1, 2, 2, 3]
        int[] a = {1, 2};
        int[] b = {2, 3};
        int[] expected = {1, 2, 2, 3};
        assertArrayEquals(expected, runCal(a, 2, b, 2));
    }

    // TC05: Trùng với TC04 (Ghi chú ghi là TC04) -> Bỏ qua

    @Test
    public void testTC06() {
        // TC06: a = [1, 2, 3, 4], n = 4, b = [], m = 0 => c = [1, 2, 3, 4]
        int[] a = {1, 2, 3, 4};
        int[] b = {};
        int[] expected = {1, 2, 3, 4};
        assertArrayEquals(expected, runCal(a, 4, b, 0));
    }

    @Test
    public void testTC07() {
        // TC07: a = [3], n = 1, b = [1], m = 1 => c = [1, 3]
        int[] a = {3};
        int[] b = {1};
        int[] expected = {1, 3};
        assertArrayEquals(expected, runCal(a, 1, b, 1));
    }

    @Test
    public void testTC08() {
        // TC08: a = [2, 3], n = 2, b = [0, 1], m = 2 => c = [0, 1, 2, 3]
        int[] a = {2, 3};
        int[] b = {0, 1};
        int[] expected = {0, 1, 2, 3};
        assertArrayEquals(expected, runCal(a, 2, b, 2));
    }

    @Test
    public void testTC09() {
        // TC09: a = [0, 1, 2, 3], n = 4, b = [4, 6, 7, 9], m = 4 => c = [0, 1, 2, 3, 4, 6, 7, 9]
        int[] a = {0, 1, 2, 3};
        int[] b = {4, 6, 7, 9};
        int[] expected = {0, 1, 2, 3, 4, 6, 7, 9};
        assertArrayEquals(expected, runCal(a, 4, b, 4));
    }

    @Test
    public void testTC10() {
        // TC10: a = [0, 1, 2], n = 3, b = [3, 4], m = 2 => c = [0, 1, 2, 3, 4]
        int[] a = {0, 1, 2};
        int[] b = {3, 4};
        int[] expected = {0, 1, 2, 3, 4};
        assertArrayEquals(expected, runCal(a, 3, b, 2));
    }
}





