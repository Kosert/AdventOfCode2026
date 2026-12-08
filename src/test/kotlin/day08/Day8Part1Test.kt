package day08

import MultipleCasesTest
import kotlin.test.Test

class Day8Part1Test : MultipleCasesTest<String, String>() {

    override val testData: List<Pair<String, String>> = listOf(
        day8TestInput to "dceacbed",
    )

    override fun execute(input: String) = day8Part1(input)

    @Test
    fun testPart1() = assertAllCases()
}

