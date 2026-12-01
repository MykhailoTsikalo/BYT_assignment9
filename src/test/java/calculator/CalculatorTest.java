package calculator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Your tests for the Calculator class.
 * <p>
 * Write at least one test for every rule in the specification (the JavaDoc in Calculator.java).
 * Above every test, write a short comment explaining WHY you test this case.
 */
class CalculatorTest {

    private static final double DELTA = 1e-9;

    private Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    // Example "happy path" test: adding two positive numbers.
    @Test
    void addReturnsSumOfTwoPositiveNumbers() {
        assertEquals(5.0, calculator.add(2.0, 3.0), DELTA);
    }

    // TODO: write your tests here

    //////////ADD

    @ParameterizedTest(name = "{0} + {1} = {2}")
    @DisplayName("add: integers/doubles, negatives and zeroes")//Checks simple addition examples
    @CsvSource({
            "2, 3, 5",
            "-5, -3, -8",
            "0.1, 0.2, 0.3",
            "-0.1, 0.1, 0",
            "5, -2.5, 2.5",
            "0.0001, 0, 0.0001"
    })
    void addReturnsSumOfTwoNumbers(double a, double b, double expected) {
        assertEquals(expected, calculator.add(a, b), DELTA);
    }

    //////////SUBTRACT

    @ParameterizedTest(name = "{0} - {1} = {2}")
    @DisplayName("subtract: argument order, negatives, decimals")//Checks simple substraction examples
    @CsvSource({
            "6, 3, 3",
            "3, 6, -3",
            "-1, 2, -3",
            "-2, -5, 3",
            "0.1, 0, 0.1",
            "5, 2.5, 2.5"
    })
    void subtractReturnsDifferenceOfTwoNumbers(double a, double b, double expected) {
        assertEquals(expected, calculator.subtract(a, b), DELTA);
    }

    //////////MULTIPLY

    @ParameterizedTest(name = "{0} * {1} = {2}")
    @DisplayName("multiply: signs, zero, decimals")//Checks simple multiplication examples
    @CsvSource({
            "2, 1, 2",
            "3, -1, -3",
            "-5, -2, 10",
            "10, 0.5, 5",
            "100.4, 0, 0",
            "-0.1, 0.2, -0.02",
            "-2, 0, 0"
    })
    void multiplyReturnsProductOfTwoNumbers(double a, double b, double expected) {
        assertEquals(expected, calculator.multiply(a, b), DELTA);
    }

    //////////DIVIDE

    @ParameterizedTest(name = "{0} / {1} = {2}")
    @DisplayName("divide: signs, zero, decimal divisor")// Checks simple examples with division
    @CsvSource({
            "1, 1, 1",
            "10, 2, 5",
            "2, -1, -2",
            "0, -10, 0",
            "1, 2, 0.5",
            "1, 3, 0.3333333333333333",
            "3, 0.5, 6"
    })
    void divideReturnsRemainderOfTwoNumbers(double a, double b, double expected) {
        assertEquals(expected, calculator.divide(a, b), DELTA);
    }

    @Test
    @DisplayName("divide: by zero returns IllegalArgumentException") //Checks proper behavior if divides by 0
    void divideByZero() {assertThrows(IllegalArgumentException.class, () -> calculator.divide(1, 0));}

    @Test
    @DisplayName("divide: zero by zero throws IllegalArgumentException") // we check it because usually 0.0/0.0 returns NaN
    void divideZeroByZero() {
        assertThrows(IllegalArgumentException.class, () -> calculator.divide(0, 0));
    }


    //////////POWER

    @ParameterizedTest(name = "{0} ^ {1} = {2}")
    @DisplayName("power: order, positive exponents and negative bases, zero exponents") //checks if order matters, results with negative bases and zero exponents
    @CsvSource({
            "1, 2, 1",
            "2, 1, 2",
            "2, 8, 256",
            "100.87, 0, 1",
            "-2, 2, 4"
    })
    void powerPositiveExponent(double base, int exponent, double expected) {
        assertEquals(expected, calculator.power(base, exponent), DELTA);
    }

    @ParameterizedTest
    @DisplayName("power: Negative exponent")
    @CsvSource({
            "1, -2, 1",
            "2, -0, 1",
            "5, -2, 0.04"
    }) //Checks if it calculates negative exponents correctly
    void powerNegativeExponent(double base, int exponent, double expected) {
        assertEquals(expected, calculator.power(base, exponent), DELTA);
    }

    @Test
    @DisplayName("power: negative exponent -> zero denominator") //if we have negative exponent it can result into 1/0 which is not possible
    void powerZeroDenominator(){
        assertThrows(IllegalArgumentException.class, () -> calculator.power(0, -1));
    }


    //////////SQRT

    @ParameterizedTest(name = "sqrt{0} = {1}")
    @DisplayName("sqrt: perfect squares, not perfect squares, decimals, zero") //Checks if it can calculate perfect, not perfect, decimal and zero squares
    @CsvSource({
            "4, 2",
            "3,  1.7320508075688772",
            "2.1, 1.44913767461894",
            "0, 0"
    })
    void sqrt(double a, double expected) {
        assertEquals(expected, calculator.sqrt(a), DELTA);
    }

    @Test
    @DisplayName("sqrt: negative") // not possible to calculate sqrt of a  negative number
    void sqrtNegative() {
        assertThrows(IllegalArgumentException.class, () -> calculator.sqrt(-1));
        assertThrows(IllegalArgumentException.class, () -> calculator.sqrt(-5));
    }


    //////////FACTORIAL

    @ParameterizedTest(name = "{0}! = {1}")
    @DisplayName("factorial: normal, zero") //checks if it calculates correct simple factorials
    @CsvSource({
            "0, 1",
            "1, 1",
            "2, 2",
            "6, 720"
    })
    void factorial(int a, int expected) {
        assertEquals(expected, calculator.factorial(a), DELTA);
    }

    @Test
    @DisplayName("factorial: negative") //not possible to have factorial of negative number
    void factorialNegative() {
        assertThrows(IllegalArgumentException.class, () -> calculator.factorial(-1));
        assertThrows(IllegalArgumentException.class, () -> calculator.factorial(-5));
    }

}
