package fpoly;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import static org.junit.jupiter.api.Assertions.*;

class MathUtilsTest {
    private final MathUtils math = new MathUtils();

    @ParameterizedTest(name = "{0} is prime")
    @ValueSource(ints = {2, 3, 5, 13, 97})
    void primeNumbers(int n) {
        assertTrue(math.isPrime(n));
    }

    @ParameterizedTest(name = "{0} is not prime")
    @ValueSource(ints = {-5, 0, 1, 4, 100})
    void nonPrimeNumbers(int n) {
        assertFalse(math.isPrime(n));
    }

    @ParameterizedTest(name = "max({0}, {1}, {2}) = {3}")
    @CsvSource({"1,2,3,3", "9,2,3,9", "1,8,3,8", "-1,-2,-3,-1", "5,5,5,5"})
    void largestOfThree(int a, int b, int c, int expected) {
        assertEquals(expected, math.max(a, b, c));
    }
}
