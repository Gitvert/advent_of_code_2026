package main.kotlin

import kotlin.collections.filter

fun day6 (lines: List<String>) {
    val lights = mutableSetOf<Light>()

    lines.forEach { line ->
        val (lhs, rhs) = line.split('-')

        val lightPairs = rhs.split(',').map { Pair(lhs.toInt(), it.toInt()) }

        lightPairs.forEach { lightPair ->
            upsertLights(lights, lightPair.first, lightPair.second)
            upsertLights(lights, lightPair.second, lightPair.first)
        }
    }

    val corners = findCorners(lights)
    val c1 = bfs(corners[0], lights)
    val c2 = bfs(corners[1], lights)
    val c3 = bfs(corners[2], lights)
    val c4 = bfs(corners[3], lights)

    val part1answer = findCenter(c1, c2, c3, c4)

    println("Day 6 part 1: $part1answer")

    day6Part2(lights, corners, c1, c2)
}

fun day6Part2(lights: MutableSet<Light>, corners: List<Light>, c1: Map<Int, Int>, c2: Map<Int, Int>) {
    corners[0].pos = Pos2d(0, 40)
    corners[1].pos = Pos2d(40, 40)
    corners[2].pos = Pos2d(40, 0)
    corners[3].pos = Pos2d(0, 0)

    lights.forEach { light ->
        if (light.pos == null) {
            val disToC1 = c1[light.id]!!
            val disToC2 = c2[light.id]!!
            light.pos = findTargetCoordinates(Pos2d(0, 40), Pos2d(40, 40), disToC1, disToC2)
        }
    }

    val xOffset = 47 - lights.first { it.id == 1}.pos!!.x
    val yOffset = 30 - lights.first { it.id == 1}.pos!!.y
    val xAnswer = lights.first {it.id == 2026}.pos!!.x + xOffset
    val yAnswer = lights.first {it.id == 2026}.pos!!.y + yOffset

    println("Day 6 part 2: $xAnswer,$yAnswer")
}

fun findTargetCoordinates(ref1Pos: Pos2d, ref2Pos: Pos2d, disToC1: Int, disToC2: Int): Pos2d {
    for (x in 0..100) {
        for (y in 0 .. 100) {
            val posToTest = Pos2d(x, y)
            if (manhattanDistance(posToTest, ref1Pos) == disToC1
                && manhattanDistance(posToTest, ref2Pos) == disToC2) {
                return posToTest
            }
        }
    }

    return Pos2d(0, 0)
}

fun upsertLights(lights: MutableSet<Light>, lhs: Int, rhs: Int) {
    if (lights.contains(Light(lhs, mutableSetOf(), null))) {
        val light = lights.first { it.id == lhs }
        light.neighbors.add(rhs)
    } else {
        val light = Light(lhs, mutableSetOf(rhs), null)
        lights.add(light)
    }
}

fun findCorners(lights: Set<Light>): List<Light> {
    return lights.filter { it.neighbors.size == 2 }
}

fun findCenter(c1: Map<Int, Int>, c2: Map<Int, Int>, c3: Map<Int, Int>, c4: Map<Int, Int>): Int {
    c1.forEach { light ->
        val c1Distance = light.value
        val c2Distance = c2[light.key]
        val c3Distance = c3[light.key]
        val c4Distance = c4[light.key]

        if (c1Distance == c2Distance && c1Distance == c3Distance && c1Distance == c4Distance) {
            return light.key
        }
    }

    return -1
}

fun bfs(start: Light, lights: Set<Light>): Map<Int, Int> {
    val distances = mutableMapOf(start.id to 0)
    val queue = ArrayDeque<Light>()

    queue.add(start)

    while (queue.isNotEmpty()) {
        val current = queue.removeFirst()

        for (neighbor in current.neighbors) {
            if (neighbor !in distances) {
                distances[neighbor] = distances.getValue(current.id) + 1
                queue.addLast(lights.first { it.id == neighbor })
            }
        }
    }

    return distances
}

data class Light(val id: Int, val neighbors: MutableSet<Int>, var pos: Pos2d?) {
    override fun equals(other: Any?): Boolean {
        return other is Light && id == other.id
    }

    override fun hashCode(): Int {
        return id.hashCode()
    }
}