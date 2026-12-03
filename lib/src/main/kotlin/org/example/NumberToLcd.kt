package org.example

fun numberToLcd(number: Int): String {
    return when (number) {
        1 -> LCD_1
        2 -> LCD_2
        3 -> LCD_3
        4 -> LCD_4
        5 -> LCD_5
        6 -> LCD_6
        7 -> LCD_7
        8 -> LCD_8
        9 -> LCD_9
        else -> LCD_0
    }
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

