package day02

private const val waypoints = "roygbv"

fun day2Part1(input: String): Int {
    var counter = 0
    var currentPointer = 0

    input.trim().forEach { next ->
        val nextIndex = waypoints.indexOf(next)
        when {
            nextIndex > currentPointer -> {
                counter += nextIndex - currentPointer
                currentPointer = nextIndex
            }
            nextIndex == currentPointer -> {
                counter += waypoints.length
            }
            else -> {
                counter += waypoints.length - currentPointer + nextIndex
                currentPointer = nextIndex
            }
        }
    }
    return counter
}

fun day2Part2(input: String): Int {
    val program = input.trim().toList()
    val values: Map<Char, Int> = waypoints.drop(1)
        .withIndex()
        .associate { it.value to it.index }
        .plus(waypoints.first() to waypoints.length)

    val sorted = program.sortedByDescending { values[it] }.joinToString(separator = "")

    return day2Part1(sorted)
}

