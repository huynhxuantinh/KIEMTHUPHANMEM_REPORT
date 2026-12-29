package fpoly;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AppTest {
    private final App app = new App();

    @ParameterizedTest(name = "isEvenNumber({0})")
    @ValueSource(ints = {2, 4})
    void acceptsEvenNumbers(int number) {
        assertTrue(app.isEvenNumber(number));
    }
}
