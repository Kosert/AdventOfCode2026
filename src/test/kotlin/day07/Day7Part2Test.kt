package day07

import MultipleCasesTest
import kotlin.test.Test

class Day7Part2Test : MultipleCasesTest<String, String>() {

    override val testData: List<Pair<String, String>> = listOf(
    )

    override fun execute(input: String) = day7Part2(input)

    @Test
    fun testPart2() = assertAllCases()
}

