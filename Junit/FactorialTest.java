package Junit;

import org.junit.Test;
import static org.junit.Assert.*;
public class FactorialTest {
    
    @Test
    public void testFactorial() {
        assertEquals(1, Factorial.factorial(0));
        assertEquals(1, Factorial.factorial(1));
        assertEquals(2, Factorial.factorial(2));
        assertEquals(6, Factorial.factorial(3));
        assertEquals(24, Factorial.factorial(4));
        assertEquals(120, Factorial.factorial(5));
        assertEquals(720, Factorial.factorial(6));
        assertEquals(5040, Factorial.factorial(7));
        assertEquals(40320, Factorial.factorial(8));
        assertEquals(362880, Factorial.factorial(9));
        assertEquals(3628800, Factorial.factorial(10));
        assertEquals(39916800, Factorial.factorial(11));
        assertEquals(479001600, Factorial.factorial(12));

        // Test for negative input
        try {
            Factorial.factorial(-1);
            fail("Expected IllegalArgumentException for negative input");
        } catch (IllegalArgumentException e) {
            // Expected exception
        }

        // Test for input greater than 12
        try {
            Factorial.factorial(13);
            fail("Expected IllegalArgumentException for input greater than 12");
        } catch (IllegalArgumentException e) {
            // Expected exception
        }
    }

    public static void main(String[] args) {
        new FactorialTest().testFactorial();
    }
}
