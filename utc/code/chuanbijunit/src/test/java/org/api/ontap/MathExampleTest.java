package org.api.ontap;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MathExampleTest {

    @BeforeEach
    void setUp() {
    }

    @AfterEach
    void tearDown() {
    }

    @Test
    void solve() {
    }

    MathExample math = new MathExample();

    @Test
    public void TC1() {
        String result=math.solve(0, 0, 0);
        assertEquals("Vô số nghiệm",result);
    }

    @Test
    public void TC2() {
        String result=math.solve(0, 0, 3);
        assertEquals("Vô nghiệm",result);
    }
    @Test
    public void TC3() {
        String result=math.solve(0, 2,4);
        assertEquals("Một nghiệm: x = -2.0",result);
    }
    @Test
    public void TC4() {
        String result=math.solve(3,1,2);
        assertEquals("Vô nghiệm",result);
    }
    @Test
    public void TC5() {
        String result=math.solve(1,2,1);
        assertEquals("Nghiệm kép: x = -1.0",result);
    }

    @Test
    public void TC6() {
        String result=math.solve(8,4,-4);
        assertEquals("Hai nghiệm phân biệt: x1 = 0.5, x2 = -1.0",result);
    }
}