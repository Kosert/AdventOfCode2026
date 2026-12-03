package day03

import MultipleCasesTest
import kotlin.test.Test

class Day3Part1Test : MultipleCasesTest<String, Int>() {

    override val testData: List<Pair<String, Int>> = listOf(
        day3TestInput to 1,
        day3TestInput1 to 1,
        day3TestInput2 to 2,
        day3TestInput3 to 5,
        day3TestInput4 to 30,
    )

    override fun execute(input: String) = day3Part1(input)

    @Test
    fun testPart1() = assertAllCases()
}