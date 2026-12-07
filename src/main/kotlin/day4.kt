package main.kotlin

fun day4 (lines: List<String>) {
    val part1Answer = lines.map { getMinInstructions(it) }.reduce { acc, value -> acc + value }
    val part2Answer = getMinInstructions(lines.joinToString(""))

    println("Day 4 part 1: $part1Answer")
    println("Day 4 part 2: $part2Answer")
}

fun getMinInstructions(barcode: String): Int {
    if (barcode.filter { it != '?' }.toSet().size <= 1) {
        return 1
    }

    val strippedBarcode = barcode.trimEnd('?')

    for (i in 2..strippedBarcode.length) {
        if (testStringPeriodicity(strippedBarcode, i)) {
            return i
        }
    }

    return strippedBarcode.length
}

fun testStringPeriodicity(barcode: String, periodicity: Int): Boolean {
    var startIndex = 0

    while (startIndex < barcode.length) {
        var index = startIndex
        val colors = mutableListOf<Char>()

        while (index < barcode.length) {
            colors.add(barcode[index])

            index += periodicity
        }

        if (colors.filter { it != '?'}.distinct().size > 1) {
            return false
        }

        startIndex++
    }

    return true
}
