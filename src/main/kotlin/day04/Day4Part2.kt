package day04

fun day4Part2(input: String): Int {
    val line = input.lines().joinToString(separator = "")

    for (counter in 1..line.length) {

        val pattern = line.take(counter)
        val chunked = line.chunked(pattern.length)
        if (chunked.all {
            pattern.zip(it)
                .all { (patternChar, char) -> char == '?' || patternChar == '?' || patternChar == char }
        }) {
            return counter
        }
    }
    error("Not found")
}