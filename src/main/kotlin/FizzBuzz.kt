package org.example

private const val ZERO = 0
private const val FIZZ = "Fizz"
private const val THREE = 3

class FizzBuzz {

    fun convert(number: Int) = if (isMultipleOfThree(number)) FIZZ else number.toString()

    private fun isMultipleOfThree(number: Int): Boolean = number % THREE == ZERO
}