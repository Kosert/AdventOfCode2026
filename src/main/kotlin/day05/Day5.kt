package day05

private sealed interface Operation {
    data class Append(val value: String) : Operation
    data class Multiply(val value: Int) : Operation
    data class Divide(val value: Int) : Operation
    data class Replace(val from: Char, val to: Char) : Operation
    data object Oct : Operation
    data object Bksp : Operation
}

private fun parseActions(input: String): List<Operation> = input.split("[")
    .filter { it.isNotBlank() }
    .map { it.substringBefore("]") }
    .map {
        when {
            it.first() == '*' -> Operation.Multiply(it.drop(1).toInt())
            it.first() == '/' -> Operation.Divide(it.drop(1).toInt())
            it.contains("->") -> Operation.Replace(it.first(), it.last())
            it == "oct" -> Operation.Oct
            it == "bksp" -> Operation.Bksp
            else -> Operation.Append(it)
        }
    }

private fun calculate(value: Int, action: Operation): Int {
    return when (action) {
        is Operation.Append -> if (value == 0) {
            action.value.toInt()
        } else {
            (value.toString() + action.value).toInt()
        }
        Operation.Bksp -> if (value.toString().length > 1) {
            value.toString().dropLast(1).toInt()
        } else {
            0
        }
        is Operation.Divide -> value / action.value
        is Operation.Multiply -> value * action.value
        Operation.Oct -> value.toString(8).toInt()
        is Operation.Replace -> value.toString().replace(action.from, action.to).toInt()
    }
}

fun day5Part1(input: String): Int {
    val buttons = parseActions(input)

    fun process(sequence: List<Operation>): Set<Int> {
        if (sequence.size == 3) {
            var result = 0
            sequence.forEach {
                result = calculate(result, it)
            }
            return setOf(result)
        }

        return buildSet {
            buttons.forEach {
                addAll(process(sequence + it))
            }
        }
    }

    return process(listOf()).sum()
}

fun day5Part2(input: String): Int {
    val buttons = parseActions(input)

    val paths = mutableMapOf<Int, List<Operation>>()

    fun process(sequence: List<Operation>, remaining: Int): Set<Int> {
        if (remaining == 0) {
            val results = mutableListOf(0)
            sequence.forEachIndexed { index, operation ->
                val newValue = calculate(results.last(), operation)
                    .takeUnless { it.toString().length > 4 }
                    ?: results.last()

                if (paths[newValue].let { it == null || it.size > index + 1 }) {
                    paths[newValue] = sequence.take(index + 1)
                }
                results.add(newValue)
            }
            return results.toSet()
        }

        return buildSet {
            buttons.forEach {
                addAll(process(sequence + it, remaining - 1))
            }
        }
    }

    val set = mutableSetOf<Int>()
    set.addAll(process(listOf(), 3))

    while (true) {
        val size = set.size

        //fixme could be optimised by checking only new paths here
        paths.values.toList().forEach {
            set.addAll(process(it, 3))
        }

        if (size == set.size) {
            break
        }
    }

    return set.sum()
}

