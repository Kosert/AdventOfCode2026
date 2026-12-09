package day09

import utils.*

private sealed interface Tile {

    val char: Char

    data object Obstruction : Tile {
        override val char: Char = '#'
    }

    data object Empty : Tile {
        override val char: Char = '.'
    }

    data class Connection(
        val connections: Set<Dir>,
    ) : Tile {
        override val char: Char = when (connections) {
            setOf(Dir.LEFT, Dir.RIGHT) -> '-'
            setOf(Dir.UP, Dir.DOWN) -> '|'
            setOf(Dir.DOWN, Dir.RIGHT) -> 'F'
            setOf(Dir.DOWN, Dir.LEFT) -> '7'
            setOf(Dir.UP, Dir.RIGHT) -> 'L'
            setOf(Dir.UP, Dir.LEFT) -> 'J'
            else -> error("Unknown: $this")
        }

        val printTime: Int = when (connections) {
            setOf(Dir.UP, Dir.DOWN) -> 2
            setOf(Dir.LEFT, Dir.RIGHT) -> 3
            setOf(Dir.DOWN, Dir.RIGHT) -> 5
            setOf(Dir.DOWN, Dir.LEFT) -> 7
            setOf(Dir.UP, Dir.RIGHT) -> 11
            setOf(Dir.UP, Dir.LEFT) -> 13
            else -> error("Unknown: $this")
        }
    }

    companion object {
        fun parse(char: Char) = when (char) {
            '#' -> Obstruction
            '.' -> Empty
            '-' -> Connection(setOf(Dir.LEFT, Dir.RIGHT))
            '|' -> Connection(setOf(Dir.UP, Dir.DOWN))
            'F' -> Connection(setOf(Dir.DOWN, Dir.RIGHT))
            '7' -> Connection(setOf(Dir.DOWN, Dir.LEFT))
            'L' -> Connection(setOf(Dir.UP, Dir.RIGHT))
            'J' -> Connection(setOf(Dir.UP, Dir.LEFT))
            else -> error("Unknown: $char")
        }
    }
}

fun day9Part1(input: String): Long {
    val grid = input.lines()
        .toList2D()
        .map2D { Tile.parse(it) }
        .map { it.toMutableList() }

    while (true) {
        var changed = false
        repeat(grid.sizeX) { x ->
            repeat(grid.sizeY) { y ->
                val position = x to y
                if (grid.getAt(position) !is Tile.Empty)
                    return@repeat

                Dir.entries.mapNotNull {
                    val neighbor = grid.getAt(position.moved(it))
                    it.takeIf {
                        neighbor == null
                            || neighbor is Tile.Obstruction
                            || (neighbor as? Tile.Connection)?.connections?.contains(it.opposite()) == false
                    }
                }.takeIf { it.size == 2 }?.let {
                    val result = Dir.entries - it.toSet()
                    grid[y][x] = Tile.Connection(result.toSet())
                    changed = true
                    return@repeat
                }

                Dir.entries.mapNotNull {
                    val neighbor = grid.getAt(position.moved(it))
                    it.takeIf {
                        (neighbor as? Tile.Connection)?.connections?.contains(it.opposite()) == true
                    }
                }.takeIf { it.size == 2 }?.let {
                    grid[y][x] = Tile.Connection(it.toSet())
                    changed = true
                    return@repeat
                }
            }
        }
        if (!changed)
            break
    }
    println()

    grid.forEach {
        it.map { it.char }.joinToString("").println()
    }

    return grid.withPositions()
        .flatMap { it.filter { it.second is Tile.Connection } }
        .sumOf { (position, it) ->
            (it as Tile.Connection).printTime * (1 + position.y + (position.x * 1000L))
        }
}

fun day9Part2(input: String): Long {
    TODO()
}