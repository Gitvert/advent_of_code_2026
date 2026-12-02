package main.kotlin

import kotlin.text.indexOf

const val RED = "oygbvr"
const val ORANGE = "ygbvro"
const val YELLOW = "gbvroy"
const val GREEN = "bvroyg"
const val BLUE = "vroygb"
const val VIOLET = "roygbv"

fun day2 (lines: List<String>) {
    day2part1(lines[0])
    day2part2(lines[0])
    println()
}

fun day2part1(line: String) {
    var current = 'r'
    var distance = 0L

    line.forEach { color ->
        distance += when (current) {
            'r' -> RED.indexOf(color)
            'o' -> ORANGE.indexOf(color)
            'y' -> YELLOW.indexOf(color)
            'g' -> GREEN.indexOf(color)
            'b' -> BLUE.indexOf(color)
            'v' -> VIOLET.indexOf(color)
            else -> 0
        } + 1

        current = color
    }

    println("Day 2 part 1: $distance")
}

fun day2part2(line: String) {
    val redCount = line.count { it == 'r' }
    val orangeCount = line.count { it == 'o' }
    val greenCount = line.count { it == 'g' }
    val blueCount = line.count { it == 'b' }
    val violetCount = line.count { it == 'v' }

    var distance = redCount * 6
    distance += (violetCount - 1) * 6 + 5
    distance += (blueCount - 1) * 6 + 5
    distance += (greenCount - 1) * 6 + 5
    distance += (orangeCount - 1) * 6 + 4

    println("Day 2 part 2: $distance")
}