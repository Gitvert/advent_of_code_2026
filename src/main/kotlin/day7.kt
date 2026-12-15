package main.kotlin

val instructionsMap = mutableMapOf<String, String>()

fun day7 (lines: List<String>) {
    lines.forEach { line ->
        val (lhs, rhs) = line.split(" is ")
        instructionsMap[lhs] = rhs
    }

    val part1Answer = applyInstructionForPart1(instructionsMap["SHOVEL"]!!)
    println("Day 7 part 1: $part1Answer")

    val part2Answer = day7part2(lines)
    println("Day 7 part 2: $part2Answer")
}

fun applyInstructionForPart1(instruction: String): Pos2d {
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
            val targetPos = applyInstructionForPart1(instructionsMap[target]!!)
            return Pos2d(targetPos.x + xDif.toInt(), targetPos.y + yDif.toInt())
        }
    }
    when {
        instruction.contains("between") -> {
            val (left, right) = instruction.split("between ")[1].split(" and ")
            val leftPos = applyInstructionForPart1(instructionsMap[left]!!)
            val rightPos = applyInstructionForPart1(instructionsMap[right]!!)
            return Pos2d((leftPos.x + rightPos.x) / 2, (leftPos.y + rightPos.y) / 2)
        }
    }

    return Pos2d(0, 0)
}

fun day7part2(lines: List<String>): Pos2d {
    val positionRegex = Regex("""[+-]\d+,[+-]\d+""")

    var xPos: Pos2d? = null
    val knownPositions = mutableMapOf<String, Pos2d>()

    while (xPos == null) {
        lines.forEach { line ->
            when {
                line.contains("is at") -> {
                    val (locationName, locationPosition) = line.split(" is at ")
                    val (x, y) = locationPosition.split(",")
                    knownPositions[locationName] = Pos2d(x.toInt(), y.toInt())
                }
            }

            when {
                line.contains("from") -> {
                    val left = line.split(" is ")[0]
                    val right = line.split("from ")[1]
                    val (xDif, yDif) = positionRegex.find(line)!!.value.split(",").map{ it.toInt() }

                    if (knownPositions.contains(right)) {
                        val rightPos = knownPositions[right]!!
                        knownPositions[left] = Pos2d(rightPos.x + xDif, rightPos.y + yDif)
                    } else if (knownPositions.contains(left)) {
                        val leftPos = knownPositions[left]!!
                        knownPositions[right] = Pos2d(leftPos.x - xDif, leftPos.y - yDif)
                    }
                }
            }

            when {
                line.contains("between") -> {
                    val middle = line.split(" is ")[0]
                    val remaining = line.split("between ")[1]
                    val (left, right) = remaining.split(" and ")

                    if (knownPositions.contains(left) && knownPositions.contains(right)) {
                        val leftPos = knownPositions[left]!!
                        val rightPos = knownPositions[right]!!

                        knownPositions[middle] = Pos2d((leftPos.x + rightPos.x) / 2, (leftPos.y + rightPos.y) / 2)
                    }

                    if (knownPositions.contains(middle) && knownPositions.contains(right)) {
                        val middlePos = knownPositions[middle]!!
                        val rightPos = knownPositions[right]!!

                        knownPositions[left] = Pos2d(
                            2 * middlePos.x - rightPos.x,
                            2 * middlePos.y - rightPos.y
                        )
                    }

                    if (knownPositions.contains(left) && knownPositions.contains(middle)) {
                        val leftPos = knownPositions[left]!!
                        val middlePos = knownPositions[middle]!!

                        knownPositions[right] = Pos2d(
                            2 * middlePos.x - leftPos.x,
                            2 * middlePos.y - leftPos.y
                        )
                    }
                }
            }
        }

        xPos = knownPositions["PG"]
    }

    return xPos
}
