public class FizzBuzz {
    public static String convert(int n) {
        boolean isFizz = n % 3 == 0;
        boolean isBuzz = n % 5 == 0;

        if (isFizz && isBuzz) return "FizzBuzz";
        if (isFizz) return "Fizz";
        if (isBuzz) return "Buzz";
        return String.valueOf(n);
    }
}