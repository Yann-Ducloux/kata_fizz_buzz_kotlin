import org.example.FizzBuzz
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.ValueSource

class FizzBuzzTest {

    @ParameterizedTest
    @ValueSource(ints = [1, 2, 4])
    @DisplayName("fizzbuzz returns same number")
    fun fizzBuzz_should_be_return_same_number(number: Int) {
        //Given
        val numberExpected = number.toString()
        val fizzBuzz = FizzBuzz()
        //Then
        val numberActual = fizzBuzz.convert(number)
        //When
        assertEquals(numberExpected, numberActual)
    }
    @ParameterizedTest
    @ValueSource(ints = [3, 6, 9])
    @DisplayName("fizzbuzz returns Fizz when number is multiple of three")
    fun fizzBuzz_should_be_return_Fizz_when_is_multiple_three(number: Int) {
        //Given
        val numberExpected = "Fizz"
        val fizzBuzz = FizzBuzz()
        //Then
        val numberActual = fizzBuzz.convert(number)
        //When
        assertEquals(numberExpected, numberActual)
    }
    @ParameterizedTest
    @ValueSource(ints = [5, 10, 20])
    @DisplayName("fizzbuzz returns FizzBuzz when number is multiple of five")
    fun fizzBuzz_should_be_return_Fizz_when_is_multiple_five(number: Int) {
        //Given
        val numberExpected = "Buzz"
        val fizzBuzz = FizzBuzz()
        //Then
        val numberActual = fizzBuzz.convert(number)
        //When
        assertEquals(numberExpected, numberActual)
    }
    @ParameterizedTest
    @ValueSource(ints = [15, 30, 45])
    @DisplayName("fizzbuzz returns FizzBuzz when number is multiple of three and five")
    fun fizzBuzz_should_be_return_FizzBuzz_when_is_multiple_three_and_five(number: Int) {
        //Given
        val numberExpected = "FizzBuzz"
        val fizzBuzz = FizzBuzz()
        //Then
        val numberActual = fizzBuzz.convert(number)
        //When
        assertEquals(numberExpected, numberActual)
    }
}