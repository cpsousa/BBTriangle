package triangle;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class TriangleTest {

    @Test
    void testEquilateral() {
        Triangle t = new Triangle(5, 5, 5);
        assertAll("equilateral triangle",
                () -> assertEquals("equilateral", t.classify()),
                () -> assertTrue(t.isEquilateral())
        );
    }

    @Test
    void testIsosceles() {
        Triangle t = new Triangle(5, 5, 8);
        assertEquals("isossceles", t.classify());
        assertTrue(t.isIsosceles());
    }

    @Test
    void testScalene() {
        Triangle t = new Triangle(4, 5, 6);
        assertAll("scalene triangle",
                () -> assertEquals("scalene", t.classify()),
                () -> assertTrue(t.isScalene()),
                () -> assertFalse(t.isRightAngled())
        );
    }

    @Test
    void testRightAngled() {
        Triangle t = new Triangle(3, 4, 5);
        assertEquals("right-angled", t.classify());
        assertTrue(t.isRightAngled());
    }

    @Test
    void testImpossible() {
        Triangle t = new Triangle(-1, 2, 3);
        assertAll("impossible triangle",
                () -> assertEquals("impossible", t.classify()),
                () -> assertTrue(t.isImpossible()),
                () -> assertEquals(-1, t.getArea())
        );
    }

    @Test
    void testIsoscelesRightAngled() {
        int side = 3;
        int hypotenuse = 4;
        Triangle t = new Triangle(side, side, hypotenuse);
        assertTrue(t.isIsosceles());
    }

}
