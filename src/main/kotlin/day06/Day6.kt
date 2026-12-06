package day06

import utils.*
import kotlin.math.*

fun day6Part1(input: String): Int {
    val connections = input.lineSequence().associate { line ->
        val id = line.substringBefore("-").toInt()
        val others = line.substringAfter("-").split(",").map { it.toInt() }.toSet()
        id to others
    }

    val allConnections = buildMap {
        putAll(connections)
        connections.forEach { (key, connected) ->
            connected.forEach {
                this[it] = this[it].orEmpty() + key
            }
        }
    }

    val accFromCorners = allConnections.entries
        .filter { it.value.size == 2 }
        .map { it.key }
        .toMutableSet()

    while (true) {
        val new = accFromCorners.flatMap {
            allConnections[it].orEmpty()
        }

        accFromCorners.addAll(new)

        if (allConnections.size - accFromCorners.size == 1) {
            return (allConnections - accFromCorners).keys.single()
        }
    }
}

fun day6Part2(input: String): String {
    val connections = input.lineSequence().associate { line ->
        val id = line.substringBefore("-").toInt()
        val others = line.substringAfter("-").split(",").map { it.toInt() }.toSet()
        id to others
    }

    val allConnections = buildMap {
        putAll(connections)
        connections.forEach { (key, connected) ->
            connected.forEach {
                this[it] = this[it].orEmpty() + key
            }
        }
    }

    allConnections.entries.groupBy { it.value.size }
        .forEach {
            println("${it.key} -> ${it.value.size}")
        }

    val corners = allConnections.entries.filter { it.value.size == 2 }.map { it.key }.println()
    val edges = findEdges(allConnections.filter { it.value.size < 4 }, corners)

    val width = sqrt(allConnections.size.toFloat()).toInt()
    val grid = List(width) { MutableList(width) { -1 } }

    listOf(
        0 to 0,
        width - 1 to 0,
        width - 1 to width - 1,
        0 to width - 1,
        0 to 0
    ).zipWithNext().forEachIndexed { index, pair ->
        val edge = edges[index]

        val xRange = IntProgression.fromClosedRange(
            rangeStart = pair.first.x,
            rangeEnd = pair.second.x,
            step = if (pair.first.x > pair.second.x) -1 else 1
        ).takeUnless { it.isEmpty() } ?: listOf(pair.first.x)

        val yRange = IntProgression.fromClosedRange(
            rangeStart = pair.first.y,
            rangeEnd = pair.second.y,
            step = if (pair.first.y > pair.second.y) -1 else 1
        ).takeUnless { it.isEmpty() } ?: listOf(pair.first.y)

        println(xRange)
        println(yRange)

        var edgeIndex = 0
        xRange.forEach { x ->
            yRange.forEach { y ->
                println("$x, $y -> ${edge[edgeIndex]}")
                grid[y][x] = edge[edgeIndex]
                edgeIndex++
            }
        }
    }

    repeat(41) { y ->
        repeat(41) { x ->
            val node = grid.getAt(x, y)!!
            val neighbors = listOf(x-1 to y, x+1 to y, x to y-1, x to y+1)
                .mapNotNull {
                    grid.getAt(it)?.let { number ->
                        number to it
                    }
                }

            val available = allConnections.getValue(node)
                .filter { it !in neighbors.map { it.first } }

            if (available.size == 1) {
                require(neighbors.count { it.first == -1 } == 1) {
                    "$node ${allConnections.getValue(node)} $neighbors"
                }
                neighbors.find { it.first == -1 }?.let {
                    grid[it.second.y][it.second.x] = available.single()
                }
            }
        }
    }

    val desiredPositions = mapOf(
        1 to (47 to 30),
        2 to (29 to 59),
        3 to (56 to 35),
    )

    var pointsOfInterest = grid.withPositions()
        .flatten()
        .sortedBy { it.second }
        .filter { it.second < 4 || it.second == 2026 }
        .toMap()

    pointsOfInterest.forEach { (position, it) ->
        println("$it -> $position" + desiredPositions[it]?.let { "Diff: ${it.x - position.x} | ${it.y - position.y}" }.orEmpty())
    }

    // move for 1 to match
    val firstDiff = pointsOfInterest.entries.first { it.value == 1 }
        .let {
            val desired = desiredPositions.getValue(it.value)
            desired.x - it.key.x to desired.y - it.key.y
        }

    pointsOfInterest = pointsOfInterest.mapKeys {
        it.key.x + firstDiff.x to it.key.y + firstDiff.y
    }

    println()
    pointsOfInterest.forEach { (position, it) ->
        println("$it -> $position" + desiredPositions[it]?.let { " diff: ${it.x - position.x} | ${it.y - position.y}" }.orEmpty())
    }

    // rotate for 2 to match
    // from law of cosines:
    // P1 = point1
    // P2 = point2
    // P3 = desired2
    run {
        val point1 = pointsOfInterest.entries.first { it.value == 1 }.key
        val point2 = pointsOfInterest.entries.first { it.value == 2 }.key
        val desiredPoint2 = desiredPositions.getValue(2)

        val radians = atan2((desiredPoint2.y - point1.y).toDouble(), (desiredPoint2.x - point1.x).toDouble())
            .minus(atan2((point2.y - point1.y).toDouble(), (point2.x - point1.x).toDouble()))

        pointsOfInterest = pointsOfInterest.mapKeys {
            Pair(
                (cos(radians) * (it.key.x - point1.x) - sin(radians) * (it.key.y - point1.y) + point1.x).roundToInt(),
                (sin(radians) * (it.key.x - point1.x) + cos(radians) * (it.key.y - point1.y) + point1.y).roundToInt()
            )
        }
    }

    pointsOfInterest.forEach { (position, it) ->
        println("$it -> $position" + desiredPositions[it]?.let { " diff: ${it.x - position.x} | ${it.y - position.y}" }.orEmpty())
    }

    //mirror along 1-2 for 3 to match
    run {
        val point1 = pointsOfInterest.entries.first { it.value == 1 }.key
        val point2 = pointsOfInterest.entries.first { it.value == 2 }.key

        val line12slope = (point2.y - point1.y).toDouble() / (point2.x - point1.x)
        val line12intercept = point1.y - line12slope * point1.x
        println("y = ${line12slope}x + $line12intercept")

        pointsOfInterest = pointsOfInterest.mapKeys {
            val x = it.key.x.toDouble()
            val y = it.key.y.toDouble()
            val d = (x + (y - line12intercept) * line12slope) / (1 + line12slope.pow(2))
            Pair(
                (2 * d - x).roundToInt(),
                (2 * d * line12slope - y + 2 * line12intercept).roundToInt()
            )
        }
    }

    pointsOfInterest.forEach { (position, it) ->
        println("$it -> $position" + desiredPositions[it]?.let { " diff: ${it.x - position.x} | ${it.y - position.y}" }.orEmpty())
    }

    return pointsOfInterest.entries.first { it.value == 2026 }.key.let { "${it.first},${it.second}" }
}

private fun findEdges(
    allConnections: Map<Int, Set<Int>>,
    corners: List<Int>
): List<List<Int>> {

    data class Light(val number: Int) : Node

    val edges = allConnections.flatMap { (key, value) ->
        value.map { Edge(Light(key), Light(it), 1) }
    }

    return listOf(
        findShortestPath(edges, Light(corners[0]), Light(corners[1]))
            .shortestPath(Light(corners[0]), Light(corners[1]))
            .map { (it as Light).number },
        findShortestPath(edges, Light(corners[1]), Light(corners[2]))
            .shortestPath(Light(corners[1]), Light(corners[2]))
            .map { (it as Light).number },
        findShortestPath(edges, Light(corners[2]), Light(corners[3]))
            .shortestPath(Light(corners[2]), Light(corners[3]))
            .map { (it as Light).number },
        findShortestPath(edges, Light(corners[3]), Light(corners[0]))
            .shortestPath(Light(corners[3]), Light(corners[0]))
            .map { (it as Light).number },
    )
}
