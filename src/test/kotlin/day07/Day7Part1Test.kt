package day07

import MultipleCasesTest
import kotlin.test.Test

class Day7Part1Test : MultipleCasesTest<String, String>() {

    override val testData: List<Pair<String, String>> = listOf(
        day7TestInput to "10185,13797",
    )

    override fun execute(input: String) = day7Part1(input)

    @Test
    fun testPart1() = assertAllCases()
}

