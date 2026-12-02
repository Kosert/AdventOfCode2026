import day01.day1Input
import day01.day1Part2
import day02.day2Input
import day02.day2Part1
import day02.day2Part2
import utils.println
import kotlin.time.measureTime


fun main() {

    measureTime {
        day2Part2(day2Input).println()
    }.println()

}