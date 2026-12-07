import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public class FizzBuzzTest {

    //normal numbers tests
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

    //fizz tests
    @Test
    void testFizz3() {
        assertEquals("Fizz", FizzBuzz.convert(3));
    }

    @Test
    void testFizz6() {
        assertEquals("Fizz", FizzBuzz.convert(6));
    }

    @Test
    void testFizz9() {
        assertEquals("Fizz", FizzBuzz.convert(9));
    }

    @Test
    void testFizz12() {
        assertEquals("Fizz", FizzBuzz.convert(12));
    }

    @Test
    void testFizz99() {
        assertEquals("Fizz", FizzBuzz.convert(99));
    }
}