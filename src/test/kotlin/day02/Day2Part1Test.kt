package day02

import MultipleCasesTest
import kotlin.test.Test

class Day2Part1Test : MultipleCasesTest<String, Int>() {

    override val testData: List<Pair<String, Int>> = listOf(
        "obbvb" to 16,
        "roygbv" to 11,
        "vbgyor" to 30,
        "vvvvvv" to 35,
    )

    override fun execute(input: String) = day2Part1(input)

    @Test
    fun testPart1() = assertAllCases()
}