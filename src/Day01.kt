import kotlin.collections.map
import kotlin.time.measureTime

/**
 * For part1 and part2, I watched the Day 1 YouTube video
 */
fun main() {
    fun part1(input: List<String>): Long {
        // convert strings to ints
        val ids: List<Int> = input.map { it.toInt() }
        // group the ids to get the counts
        val eachCount = ids.groupingBy { it }.eachCount()
        // sort the entries by the count from highest to lowest
        val idsWithCount = eachCount.entries.sortedByDescending { it.value }
        // get the ids based on the top 3 highest counts, then multiply them together
        return idsWithCount.take(3).map { it.key.toLong() }.reduce { acc, i -> acc * i }
    }

    fun part2(input: List<String>): Long {
        // convert strings to ints
        val ids: List<Int> = input.map { it.toInt() }
        // group the ids to get the counts
        val eachCount = ids.groupingBy { it }.eachCount()
        // sort the entries by the count from lowest to highest
        val idsWithCount = eachCount.entries.sortedBy { it.value }
        // get the ids based on the top 3 lowest counts, then multiply them together
        return idsWithCount.take(3).map { it.key.toLong() }.reduce { acc, i -> acc * i }
    }

    // Test if implementation meets criteria from the description, like:
    check(
        part1(
            listOf(
                "57", "57", "55", "57", "76", "78", "57", "45", "43",
                "78", "43", "76", "43", "78", "57", "45", "57", "76", "43", "43", "76"
            )
        ) == 186276L
    )

    // Or read a large test input from the `src/Day01_test.txt` file:
    val testInput = readInput("Day01_test")
    check(part1(testInput) == 186276L)

    // Read the input from the `src/Day01.txt` file.
    val input = readInput("Day01")

    measureTime {
        part1(input).println()
    }.let(::println)

    measureTime {
        part2(input).println()
    }.let(::println)

}