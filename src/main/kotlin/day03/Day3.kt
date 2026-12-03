package day03

import utils.*

private const val GROUND = '.'
private const val TREE = '#'

fun day3Part1(input: String): Int {
    val map: List2D<Char> = input.lines().toList2D()

    val width = map.first().size
    val height = map.size

    val squares = mutableSetOf<Set<Pair<Int, Int>>>()
    map.forEachIndexed2D { (x, y), it ->
        if (it == GROUND)
            return@forEachIndexed2D

        val xCandidates = (x + 1).until(width).filter { map.getAt(it, y) == TREE }
        val yCandidates = (y + 1).until(height).filter { map.getAt(x, it) == TREE }

        xCandidates.forEach { testX ->
            yCandidates.forEach { testY ->
                // squares, not rectangles...
                if (testX - x != testY - y) {
                    return@forEach
                }

                if (map.getAt(testX, testY) == TREE) {
                    squares.add(
                        setOf(x to y, testX to y, x to testY, testX to testY)
                    )
                }
            }
        }
    }

    return squares.size
}

fun day3Part2(input: String): Int {
    val map: List2D<Char> = input.lines().toList2D()

    val squares = mutableSetOf<Set<Pair<Int, Int>>>()

    val trees = map.withPositions()
        .flatMap { row -> row.filter { it.second == TREE } }
        .map { it.first }

    trees.forEach { tree ->
        trees.forEach { secondTree ->
            val vectorX = tree.x - secondTree.x
            val vectorY = tree.y - secondTree.y

            val rotatedVectorX = secondTree.x - vectorY
            val rotatedVectorY = secondTree.y + vectorX
            val thirdTree = (rotatedVectorX to rotatedVectorY)
                .takeIf { it in trees }
                ?: return@forEach

            val fourthTree = (thirdTree.x + vectorX to thirdTree.y + vectorY)
                .takeIf { it in trees }
                ?: return@forEach

            setOf(tree, secondTree, thirdTree, fourthTree)
                .takeIf { it.size == 4 }
                ?.let { squares.add(it) }
        }
    }

    return squares.size
}