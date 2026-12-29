package fpoly;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import static org.junit.jupiter.api.Assertions.*;

class AppBoundaryTest {
    private final App app = new App();

    @Test
    void oddNumberIsNotEven() {
        assertFalse(app.isEvenNumber(3));
    }

    @ParameterizedTest(name = "Even boundary: {0}")
    @ValueSource(ints = {0, -6})
    void zeroAndNegativeEven(int n) {
        assertTrue(app.isEvenNumber(n));
    }
}
