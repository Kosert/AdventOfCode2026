package day04

import MultipleCasesTest
import utils.println
import kotlin.test.Test

class Day4Part2Test : MultipleCasesTest<String, Int>() {

    override val testData: List<Pair<String, Int>> = listOf(
        day4TestInput2 to 16,
    )

    override fun execute(input: String) = day4Part2(input)

    @Test
    fun testPart2() = assertAllCases()
}