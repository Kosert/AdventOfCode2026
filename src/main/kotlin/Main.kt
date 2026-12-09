import day01.day1Input
import day01.day1Part2
import day02.day2Input
import day02.day2Part1
import day02.day2Part2
import day06.day6Input
import day06.day6Part1
import day06.day6Part2
import day07.day7Input
import day07.day7Part1
import day07.day7Part2
import day08.day8Input
import day08.day8Part1
import day08.day8Part2
import day09.day9Input
import day09.day9Part1
import day09.day9Part2
import day09.day9TestInput
import utils.println
import kotlin.time.measureTime


fun main() {

    measureTime {
        day9Part2(day9Input).println()
    }.println()

}