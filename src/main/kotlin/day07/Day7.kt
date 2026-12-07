package day07

import utils.Position
import utils.println
import utils.x
import utils.y
import kotlin.collections.forEach
import kotlin.collections.getValue
import kotlin.collections.set


sealed interface Location {
    val id: String
    fun dependencies(): Set<String>

    data class At(override val id: String, val position: Position) : Location {
        override fun dependencies(): Set<String> = emptySet()
    }

    data class Relative(override val id: String, val vector: Position, val otherId: String) : Location {
        override fun dependencies(): Set<String> = setOf(otherId)
    }

    data class Between(override val id: String, val firstId: String, val secondId: String) : Location {
        override fun dependencies(): Set<String> = setOf(firstId, secondId)
    }

    data class ReverseBetween(override val id: String, val otherId: String, val betweenId: String) : Location {
        override fun dependencies(): Set<String> = setOf(otherId, betweenId)
    }
}

private fun parse(input: String) = input.lineSequence().map { line ->
    val id = line.substringBefore(" ")
    when {
        line.contains("is at") -> {
            val position = line.substringAfterLast(" ").split(",").let {
                it[0].toInt() to it[1].toInt()
            }
            Location.At(id, position)
        }
        line.contains("between") -> {
            val (first, second) = line.substringAfter("between")
                .split("and")
                .map { it.trim() }
            Location.Between(id, first, second)
        }
        else -> {
            val (x, y) = line.split(" ")
                .first { it.contains(",") }
                .split(",")
                .map {
                    if (it.startsWith("-"))
                        -it.drop(1).toInt()
                    else
                        it.drop(1).toInt()
                }
            val otherId = line.substringAfterLast(" ")
            Location.Relative(id, x to y, otherId)
        }
    }
}.groupBy { it.id }

fun day7Part1(input: String): String {
    val locations = parse(input)
        .mapValues {
            it.value.firstOrNull { it is Location.At } ?: it.value.firstOrNull { it is Location.At } ?: it.value.first()
        }
        .toMutableMap()

    fun getDependencies(ids: Set<String>): Set<String> {
        val thisDeps = ids.flatMap { locations.getValue(it).dependencies() }.toSet()
        return if (thisDeps.isNotEmpty())
            thisDeps + getDependencies(thisDeps)
        else emptySet()
    }

    val target = "SHOVEL"
    val required = getDependencies(setOf(target)) + target

    while (true) {
        val toCalculate = required.firstOrNull {
            val deps = locations.getValue(it).dependencies()
            deps.isNotEmpty() && deps.all { locations.getValue(it).dependencies().isEmpty() }
        }?.let { locations.getValue(it) }

        when (toCalculate) {
            is Location.Between -> {
                val firstAt = locations.getValue(toCalculate.firstId) as Location.At
                val secondAt = locations.getValue(toCalculate.secondId) as Location.At

                locations[toCalculate.id] = Location.At(
                    id = toCalculate.id,
                    position = Pair(
                        listOf(firstAt.position.x, secondAt.position.x).average().toInt(),
                        listOf(firstAt.position.y, secondAt.position.y).average().toInt(),
                    )
                )
            }
            is Location.Relative -> {
                val otherAt = locations.getValue(toCalculate.otherId) as Location.At
                locations[toCalculate.id] = Location.At(
                    id = toCalculate.id,
                    position = Pair(
                        otherAt.position.x + toCalculate.vector.x,
                        otherAt.position.y + toCalculate.vector.y
                    )
                )
            }
            else -> break
        }
    }

    val shovel = locations.getValue(target) as Location.At
    return shovel.position.let { "${it.x},${it.y}" }
}


fun day7Part2(input: String): String {
    TODO()
}