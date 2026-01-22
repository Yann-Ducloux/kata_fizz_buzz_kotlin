package org.example

private const val ZERO = 0
private const val THREE = 3
private const val FIVE = 5
private const val FIZZBUZZ = "FizzBuzz"
private const val FIZZ = "Fizz"
private const val BUZZ = "Buzz"

private const val START_LIST_FIZZ_BUZZ = 1

class FizzBuzz {
    fun compute(number: Int) {
        for (i in START_LIST_FIZZ_BUZZ..number) {
            println(convert(i))
        }
    }
    fun convert(number: Int): String {
        return when {
            (isMultipleOf(number, THREE) && isMultipleOf(number, FIVE)) -> FIZZBUZZ
            (isMultipleOf(number, THREE)) -> FIZZ
            (isMultipleOf(number, FIVE)) -> BUZZ
            else -> number.toString()
        }
    }
    private fun isMultipleOf(number: Int, multiple: Int): Boolean = number % multiple == ZERO
}