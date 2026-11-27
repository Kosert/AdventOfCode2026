import day01.day1Input
import day01.day1Part1
import utils.println
import kotlin.time.measureTime


fun main() {

    measureTime {
        day1Part1(day1Input).println()
    }.println()

}