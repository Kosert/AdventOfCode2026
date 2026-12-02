package day02

import MultipleCasesTest
import kotlin.test.Test

class Day2Part2Test : MultipleCasesTest<String, Int>() {

    override val testData: List<Pair<String, Int>> = listOf(
        "rybryb" to 32,
        "vrvbvg" to 33,
        "groovyyoyo" to 55,
        "roygbvroygbvroygbv" to 103,
    )

    override fun execute(input: String) = day2Part2(input)

    @Test
    fun testPart2() = assertAllCases()
}