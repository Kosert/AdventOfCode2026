package day06

import MultipleCasesTest
import kotlin.test.Test

class Day6Part2Test : MultipleCasesTest<String, String>() {

    override val testData: List<Pair<String, String>> = listOf()

    override fun execute(input: String) = day6Part2(input)

    @Test
    fun testPart2() = assertAllCases()
}

