package main.kotlin

val LEFT = Pos2d(-1, 0)
val RIGHT = Pos2d(1, 0)
val UP = Pos2d(0, -1)
val DOWN = Pos2d(0, 1)

val trees = mutableSetOf<Pos2d>()

fun day3 (lines: List<String>) {
    val maxIndex = lines.size - 1
    var numSquaresWithoutRotation = 0L
    var numSquaresWithRotation = 0L

    lines.forEachIndexed { y, row ->
        row.forEachIndexed { x, cell ->
            if (cell == '#') {
                trees.add(Pos2d(x, y))
            }
        }
    }

    trees.forEach { tree ->
        for (i in 1 .. maxIndex - tree.x) {
            if (findMatchingCorner(tree, RIGHT, i)) {
                numSquaresWithoutRotation++
            }

            for (j in 1 .. maxIndex - tree.y) {
                if (isRotatedSquare(tree, Pos2d(i, j))) {
                    numSquaresWithRotation++
                }
            }
        }
    }

    println("Day 3 part 1: $numSquaresWithoutRotation")
    println("Day 3 part 2: ${numSquaresWithoutRotation + numSquaresWithRotation}")
    println()
}

fun findMatchingCorner(pos2d: Pos2d, dir: Pos2d, distance: Int): Boolean {
    val lookingForPos = Pos2d(pos2d.x + dir.x * distance, pos2d.y + dir.y * distance)

    return if (trees.contains(lookingForPos)) {
        if (dir == LEFT) {
            true
        } else {
            findMatchingCorner(
                lookingForPos,
                when (dir) {
                    RIGHT -> DOWN
                    DOWN -> LEFT
                    else -> UP
                },
                distance
            )
        }
    } else {
        false
    }
}

fun isRotatedSquare(topLeft: Pos2d, offset: Pos2d): Boolean {
    val topRight = Pos2d(topLeft.x + offset.x, topLeft.y + offset.y)
    val bottomRight = Pos2d(topRight.x + offset.y * -1, topRight.y + offset.x)
    val bottomLeft = Pos2d(bottomRight.x + offset.x * -1, bottomRight.y + offset.y * -1)

    return (trees.contains(topRight)
            && trees.contains(bottomRight)
            && trees.contains(bottomLeft))
}