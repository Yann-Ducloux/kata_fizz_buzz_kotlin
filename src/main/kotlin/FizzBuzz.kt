package org.example

private const val ZERO = 0
private const val FIZZ = "Fizz"
private const val THREE = 3
private const val FIVE = 5

private const val BUZZ = "Buzz"

class FizzBuzz {

    fun convert(number: Int): String {
        return when {
            (isMultipleOf(number, THREE)) -> FIZZ
            (isMultipleOf(number, FIVE)) -> BUZZ
            else -> number.toString()
        }
    }

    private fun isMultipleOf(number: Int, multiple: Int): Boolean = number % multiple == ZERO
}