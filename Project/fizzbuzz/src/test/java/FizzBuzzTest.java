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
    // buzz test

    @Test
    void testBuzz5() {
        assertEquals("Buzz", FizzBuzz.convert(5));
    }

    @Test
    void testBuzz10() {
        assertEquals("Buzz", FizzBuzz.convert(10));
    }

    @Test
    void testBuzz20() {
        assertEquals("Buzz", FizzBuzz.convert(20));
    }

    @Test
    void testBuzz95() {
        assertEquals("Buzz", FizzBuzz.convert(95));
    }

    @Test
    void testBuzz100() {
        assertEquals("Buzz", FizzBuzz.convert(100));
    }

}