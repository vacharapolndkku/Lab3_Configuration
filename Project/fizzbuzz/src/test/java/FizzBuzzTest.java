import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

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

    @ParameterizedTest(name = "{0} returns Fizz")
    @ValueSource(ints = {3, 6, 9, 12, 99})
    void multipleOfThreeReturnsFizz(int input) {
        assertEquals("Fizz", FizzBuzz.convert(input));
    }

    @ParameterizedTest(name = "{0} returns Buzz")
    @ValueSource(ints = {5, 10, 20, 95, 100})
    void multipleOfFiveReturnsBuzz(int input) {
        assertEquals("Buzz", FizzBuzz.convert(input));
    }

    @ParameterizedTest(name = "{0} returns FizzBuzz")
    @ValueSource(ints = {15, 30, 45, 60, 90})
    void multipleOfThreeAndFiveReturnsFizzBuzz(int input) {
        assertEquals("FizzBuzz", FizzBuzz.convert(input));
    }
}