package main.kotlin

import kotlin.math.abs

data class Pos2d(val x: Int, val y: Int)

fun manhattanDistance(a: Pos2d, b: Pos2d): Int {
    return abs(a.x - b.x) + abs(a.y - b.y)
}

