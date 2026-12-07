import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public class FizzBuzzTest {

    @ParameterizedTest(name = "{0} returns \"{1}\"")
    @CsvSource({
        "1, 1",
        "2, 2",
        "4, 4",
        "7, 7",
        "98, 98"
    })
    void normalNumberReturnsItself(int input, String expected) {
        assertEquals(expected, FizzBuzz.convert(input));
    }
}