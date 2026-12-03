package org.example

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.TestInstance
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.Arguments
import org.junit.jupiter.params.provider.Arguments.arguments
import org.junit.jupiter.params.provider.FieldSource

/*
- DONE: 0
- DONE: 1
- DONE: 2
- DONE: @ParameterizedTest
- DONE: 3
- DONE: ...
- DONE: 9
- Two digits
- Three digits
- Negative numbers (come up with our own negative symbol syntax)
 */
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class NumberToLcdTests {
    @ParameterizedTest
    @FieldSource("singleDigitIntegersAndLcdDigits")
    fun integerToLcdDigit(input: Int, expected: String) {
        val result = numberToLcd(input)
        assertEquals(expected, result)
    }

    private val singleDigitIntegersAndLcdDigits: List<Arguments> = listOf(
        arguments(0, LCD_0),
        arguments(1, LCD_1),
        arguments(2, LCD_2),
        arguments(3, LCD_3),
        arguments(4, LCD_4),
        arguments(5, LCD_5),
        arguments(6, LCD_6),
        arguments(7, LCD_7),
        arguments(8, LCD_8),
        arguments(9, LCD_9),
        arguments(10, LCD_10),
    )
}

private val LCD_0 = """
     _
    | |
    |_|
""".trimIndent()
private val LCD_1 = """

    |
    |
""".trimIndent()
private val LCD_2 = """
     _
     _|
    |_
""".trimIndent()
private val LCD_3 = """
     _
     _|
     _|
""".trimIndent()
private val LCD_4 = """

    |_|
      |
""".trimIndent()
private val LCD_5 = """
     _
    |_
     _|
""".trimIndent()
private val LCD_6 = """
     _
    |_
    |_|
""".trimIndent()
private val LCD_7 = """
     _
      |
      |
""".trimIndent()
private val LCD_8 = """
     _
    |_|
    |_|
""".trimIndent()
private val LCD_9 = """
     _
    |_|
     _|
""".trimIndent()
private val LCD_10 = """
     _
   || |
   ||_|
""".trimIndent()
