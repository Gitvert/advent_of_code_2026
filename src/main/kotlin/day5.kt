package main.kotlin

val possibleDisplayNumbers = mutableSetOf(0L)

fun day5 (lines: List<String>) {
    day5Part1()
    day5Part2()
}

fun day5Part1() {
    val buttons = mutableListOf(0, 1, 2, 3, 4, 5, 6, 7, 8)

    val singlePresses = buttons.map { listOf(it) }
    val doublePresses = buttons.flatMap { a ->
        buttons.map { b -> listOf(a, b) }
    }
    val triplePresses = buttons.flatMap { a ->
        buttons.flatMap { b ->
            buttons.map { c -> listOf(a, b, c) }
        }
    }

    val allPresses = singlePresses + doublePresses + triplePresses
    val possibleResults = mutableSetOf<Long>()

    allPresses.forEach { presses ->
        var displayValue = 0L
        presses.forEach { press ->
            displayValue = pressButton(displayValue, press)
        }
        possibleResults.add(displayValue)
    }

    val part1Answer = possibleResults.sum()

    println("Day 5 part 1: $part1Answer")
}

fun day5Part2() {
    while (true) {
        val currentPass = possibleDisplayNumbers.toSet()
        currentPass.forEach { pressAllButtons(it) }

        if (currentPass.size == possibleDisplayNumbers.size) {
            break
        }
    }

    val part2Answer = possibleDisplayNumbers.sum()

    println("Day 5 part 2: $part2Answer")
}

fun pressButton(displayValue: Long, button: Int): Long {
    return when(button) {
        0 -> button0(displayValue)
        1 -> button1(displayValue)
        2 -> button2(displayValue)
        3 -> button3(displayValue)
        4 -> button4(displayValue)
        5 -> button5(displayValue)
        6 -> button6(displayValue)
        7 -> button7(displayValue)
        8 -> button8(displayValue)
        else -> displayValue
    }
}

fun pressAllButtons(displayValue: Long) {
    possibleDisplayNumbers.add(button0(displayValue))
    possibleDisplayNumbers.add(button1(displayValue))
    possibleDisplayNumbers.add(button2(displayValue))
    possibleDisplayNumbers.add(button3(displayValue))
    possibleDisplayNumbers.add(button4(displayValue))
    possibleDisplayNumbers.add(button5(displayValue))
    possibleDisplayNumbers.add(button6(displayValue))
    possibleDisplayNumbers.add(button7(displayValue))
    possibleDisplayNumbers.add(button8(displayValue))
}

fun button0(displayValue: Long): Long {
    val newValue = displayValue.toString(10).replace('0', '9').toLong()
    return if (newValue <= 9999) newValue else displayValue
}

fun button1(displayValue: Long): Long {
    val newValue = displayValue.toString(8).toLong()
    return if (newValue <= 9999) newValue else displayValue
}

fun button2(displayValue: Long): Long {
    val newValue = displayValue.toString(10).replace('1', '9').toLong()
    return if (newValue <= 9999) newValue else displayValue
}

fun button3(displayValue: Long): Long {
    val newValue = displayValue * 6
    return if (newValue <= 9999) newValue else displayValue
}

fun button4(displayValue: Long): Long {
    val newValue = (displayValue.toString(10) + "7").toLong()
    return if (newValue <= 9999) newValue else displayValue
}

fun button5(displayValue: Long): Long {
    val newValue =  try {
        displayValue.toString(10).dropLast(1).toLong()
    } catch (e: NumberFormatException) {
        0L
    }

    return if (newValue <= 9999) newValue else displayValue
}

fun button6(displayValue: Long): Long {
    val newValue =  (displayValue.toString(10) + "5").toLong()
    return if (newValue <= 9999) newValue else displayValue
}

fun button7(displayValue: Long): Long {
    val newValue =  displayValue * 9
    return if (newValue <= 9999) newValue else displayValue
}

fun button8(displayValue: Long): Long {
    val newValue =  displayValue / 2
    return if (newValue <= 9999) newValue else displayValue
}
