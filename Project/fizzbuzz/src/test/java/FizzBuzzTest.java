import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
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

    @Test
    void testFizzBuzz15() {
        assertEquals("FizzBuzz", FizzBuzz.convert(15));
    }

    @Test
    void testFizzBuzz30() {
        assertEquals("FizzBuzz", FizzBuzz.convert(30));
    }

    @Test
    void testFizzBuzz45() {
        assertEquals("FizzBuzz", FizzBuzz.convert(45));
    }

    @Test
    void testFizzBuzz60() {
        assertEquals("FizzBuzz", FizzBuzz.convert(60));
    }

    @Test
    void testFizzBuzz90() {
        assertEquals("FizzBuzz", FizzBuzz.convert(90));
    }

}