package day04

private val ALL_COLORS = "roygbv".toList()

private fun generatePatterns(code: String): List<String> {
    var patterns = listOf("")
    code.forEach { char ->
        patterns = if (char == '?') {
            patterns.flatMap { pattern -> ALL_COLORS.map { pattern + it } }
        } else {
            patterns.map { it + char }
        }
    }
    return patterns
}


private fun checkPattern(line: String, pattern: String): Boolean {
    return line.chunked(pattern.length).all {
        pattern.zip(it).all { (patternChar, char) ->
            char == '?' || patternChar == char
        }
    }
}

fun day4Part1(input: String): Int {
    return input.lineSequence().map { line ->
        for (counter in 1..line.length) {
            val patterns = generatePatterns(line.take(counter))

            if (patterns.any { checkPattern(line, it) }) {
                return@map counter
            }
        }
        error("Not found")
    }.sum()
}