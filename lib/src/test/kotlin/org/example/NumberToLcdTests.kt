package org.example

import org.junit.jupiter.api.Assertions.assertEquals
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
- 3
- ...
- 9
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
