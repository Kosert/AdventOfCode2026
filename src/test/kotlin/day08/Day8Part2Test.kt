package day08

import MultipleCasesTest
import kotlin.test.Test

class Day8Part2Test : MultipleCasesTest<String, String>() {

    override val testData: List<Pair<String, String>> = listOf(
        day8TestInput to "edebcaac",
    )

    override fun execute(input: String) = day8Part2(input)

    @Test
    fun testPart2() = assertAllCases()
}

