package day01

import utils.println

fun day1Part1(input: String): Int = input.lineSequence()
    .groupingBy { it }
    .eachCount()
    .entries
    .sortedBy { it.value }
    .takeLast(3)
    .also { it.println() }
    .map { it.key.toInt() }
    .reduce { acc, next -> acc * next }

fun day1Part2(input: String): Int = input.lineSequence()
    .groupingBy { it }
    .eachCount()
    .entries
    .sortedBy { it.value }
    .take(3)
    .also { it.println() }
    .map { it.key.toInt() }
    .reduce { acc, next -> acc * next }