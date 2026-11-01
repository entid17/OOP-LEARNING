package Bai8;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MathUtilsTest {

    @BeforeAll
    static void beforeAll() {
        System.out.println("=== Bắt đầu chạy MathUtilsTest ===");
    }

    @AfterAll
    static void afterAll() {
        System.out.println("=== Kết thúc ===");
    }

    @Test
    void testMaxGreater() {
        assertEquals(8, MathUtils.max(8, 3));
    }

    @Test
    void testMaxEqual() {
        assertEquals(5, MathUtils.max(5, 5));
    }

    @Test
    void testMaxLess() {
        assertEquals(9, MathUtils.max(2, 9));
    }

    @Test
    void testMaxAtMin() {
        assertEquals(
                Integer.MIN_VALUE,
                MathUtils.max(Integer.MIN_VALUE, Integer.MIN_VALUE)
        );
    }

    @Test
    void testMaxNearMin() {
        assertEquals(
                Integer.MIN_VALUE + 1,
                MathUtils.max(Integer.MIN_VALUE, Integer.MIN_VALUE + 1)
        );
    }

    @Test
    void testMaxNearMax() {
        assertEquals(
                Integer.MAX_VALUE,
                MathUtils.max(Integer.MAX_VALUE - 1, Integer.MAX_VALUE)
        );
    }

    @Test
    void testMaxAtMax() {
        assertEquals(
                Integer.MAX_VALUE,
                MathUtils.max(Integer.MAX_VALUE, Integer.MAX_VALUE)
        );
    }

    @Test
    void testMaxExtremes() {
        assertEquals(
                Integer.MAX_VALUE,
                MathUtils.max(Integer.MAX_VALUE, Integer.MIN_VALUE)
        );
    }

    @Test
    void testDividePositive() {
        assertEquals(5, MathUtils.divide(10, 2));
    }

    @Test
    void testDivideNegative() {
        assertEquals(-5, MathUtils.divide(10, -2));
    }

    @Test
    void testDivideByZero() {
        assertThrows(
                IllegalArgumentException.class,
                () -> MathUtils.divide(10, 0)
        );
    }

    @Test
    void testDivideWithRemainder() {
        assertEquals(3, MathUtils.divide(7, 2));
    }
}
