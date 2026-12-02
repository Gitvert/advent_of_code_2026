package main.kotlin

fun day1 (lines: List<String>) {
    val idCount = mutableMapOf<Long, Long>()

    lines.forEach {
        idCount[it.toLong()] = idCount.getOrElse(it.toLong()) { 0L } + 1
    }

    val answerPart1 = idCount.entries
        .sortedByDescending { it.value }
        .take(3)
        .map { it.key }
        .reduce { acc, value -> acc * value }

    val answerPart2 = idCount.entries
        .sortedBy { it.value }
        .take(3)
        .map { it.key }
        .reduce { acc, value -> acc * value }

    println("Day 1 part 1: $answerPart1")
    println("Day 1 part 2: $answerPart2")
    println()
}