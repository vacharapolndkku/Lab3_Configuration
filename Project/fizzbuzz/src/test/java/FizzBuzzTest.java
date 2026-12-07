
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class FizzBuzzTest {

    @Test
    void testNormalNumber1() {
        assertEquals("1", FizzBuzz.convert(1));
    }

    @Test
    void testNormalNumber2() {
        assertEquals("2", FizzBuzz.convert(2));
    }

    @Test
    void testNormalNumber4() {
        assertEquals("4", FizzBuzz.convert(4));
    }

    @Test
    void testNormalNumber7() {
        assertEquals("7", FizzBuzz.convert(7));
    }

    @Test
    void testNormalNumber98() {
        assertEquals("98", FizzBuzz.convert(98));
    }
}
