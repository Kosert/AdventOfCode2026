package day03

import MultipleCasesTest
import kotlin.test.Test

class Day3Part2Test : MultipleCasesTest<String, Int>() {

    override val testData: List<Pair<String, Int>> = listOf(
        day3TestInputPart2 to 1,
        day3TestInputPart2_1 to 1,
        day3TestInputPart2_2 to 1,
        day3TestInputPart2_3 to 1,
        day3TestInputPart2_4 to 6,
    )

    override fun execute(input: String) = day3Part2(input)

    @Test
    fun testPart2() = assertAllCases()
}