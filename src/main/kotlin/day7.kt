package main.kotlin

val instructionsMap = mutableMapOf<String, String>()

fun day7 (lines: List<String>) {
    lines.forEach { line ->
        val (lhs, rhs) = line.split(" is ")
        instructionsMap[lhs] = rhs
    }

    val part1Answer = applyInstruction(instructionsMap["SHOVEL"]!!)
    println("Day 7 part 1: $part1Answer")
}

fun applyInstruction(instruction: String): Pos2d {
    when {
        instruction.contains("at") -> {
            val (x, y) = instruction.split("at ")[1].split(",")
            return Pos2d(x.toInt(), y.toInt())
        }
    }
    when {
        instruction.contains("from") -> {
            val target = instruction.split("from ")[1]
            val (xDif, yDif) = instruction.split(" from")[0].split(",")
            val targetPos = applyInstruction(instructionsMap[target]!!)
            return Pos2d(targetPos.x + xDif.toInt(), targetPos.y + yDif.toInt())
        }
    }
    when {
        instruction.contains("between") -> {
            val (left, right) = instruction.split("between ")[1].split(" and ")
            val leftPos = applyInstruction(instructionsMap[left]!!)
            val rightPos = applyInstruction(instructionsMap[right]!!)
            return Pos2d((leftPos.x + rightPos.x) / 2, (leftPos.y + rightPos.y) / 2)
        }
    }

    return Pos2d(0, 0)
}
