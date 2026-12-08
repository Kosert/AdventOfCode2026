package day08

private fun parse(
    input: String
): Triple<String, Int, Int> = input.lines()
    .map { it.split(":").last().trim() }
    .let { Triple(it[0], it[1].toInt(), it[2].toInt()) }

fun day8Part1(input: String): String {
    val (seed, start, length) = parse(input)

    val generated = buildString {
        append(seed)

        var n = 1
        while (this.length < start + length) {
            println(n)
            val section = this.drop(n - 1).take(n).reversed()
            this.append(section)
            n++
        }
    }

    return generated.drop(start - 1).take(length)
}

fun day8Part2(input: String): String {
    val (seed, s, length) = parse(input)
    val start = s + 100000000000000L

    var steps = 0
    var totalLength = seed.length.toLong()
    while (totalLength < start - 1 + length) {
        steps++
        totalLength += steps
    }

    val generated = buildString {
        append(seed)

        var n = 1
        while (this.length < steps * 2) {
            val section = this.drop(n - 1).take(n).reversed()
            this.append(section)
            n++
        }
    }

    val lastSection = generated.drop(steps - 1).take(steps).reversed()
    return lastSection
        .takeLast((totalLength - start + 1).toInt())
        .take(length)
}



