import day01.day1Input
import day01.day1Part2
import day02.day2Input
import day02.day2Part1
import day02.day2Part2
import day06.day6Input
import day06.day6Part1
import day06.day6Part2
import utils.println
import kotlin.time.measureTime


fun main() {

    measureTime {
        day6Part2(day6Input).println()
    }.println()

}