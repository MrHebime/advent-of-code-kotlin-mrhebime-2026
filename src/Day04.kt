import kotlin.time.measureTime

const val ILLEGIBLE_COLOR = '?'

/**
 * I attempted this before watching the Day 4 YouTube video
 * but struggled with handling the question marks.
 * For parts 1 and 2, I am using Márton's 2nd solution from the Day 4 YouTube video
 **/
fun main() {

    fun findMinStartPattern(barcode: String, uniqueChars: Set<Char>): String {
        val startIndex = 0
        var endIndex = startIndex + 1
        var pattern = barcode.substring(startIndex, endIndex)

        while (endIndex < barcode.lastIndex && !uniqueChars.all { it in pattern }) {
            endIndex++
            pattern = barcode.substring(startIndex, endIndex)
        }
        println("minStartPattern: $pattern")
        return pattern
    }

    fun isValidPattern(barcode: String, pattern: String): Boolean {
        var barcodeIndex = 0
        var patternIndex = 0
        while (barcodeIndex <= barcode.lastIndex) {
            while (patternIndex <= pattern.lastIndex) {
                if (pattern[patternIndex] == barcode[barcodeIndex]) {
                    println("Match barcode: ${barcode[barcodeIndex]} and pattern: ${pattern[patternIndex]}")
                    barcodeIndex++
                    patternIndex++
                } else {
                    println("Not a Match barcode: ${barcode[barcodeIndex]} and pattern: ${pattern[patternIndex]}")
                    println("Not a valid pattern: $pattern")
                    return false
                }
                if (patternIndex > pattern.lastIndex) {
                    // reset the pattern
                    println("At the end of the pattern, reset the pattern")
                    patternIndex = 0
                }
                if (barcodeIndex > barcode.lastIndex) {
                    println("At the end of the barcode, $pattern is valid pattern")
                    return true
                }
            }
        }
        return true
    }

    fun part1Mine(input: List<String>): Int {
        var totalInstructions = 0
        for (barcode in input) {
            println("barcode: $barcode")
            val uniqueChars: Set<Char> = barcode.filter { it != ILLEGIBLE_COLOR }.toSet()
            println("uniqueChars: $uniqueChars")
            if (uniqueChars.isEmpty() || uniqueChars.size == 1) {
                // This means it only contains '?'s and/or one unique character
                // The shortest substring length will be 1
                // Add the shortest substring length to the running total
                totalInstructions += 1
            } else {
                if (barcode.contains(ILLEGIBLE_COLOR)) {
                    var shortestLength = 1
                    // I wasn't sure how to handle illegible colors
                    // add the shortest substring length to the running total
                    totalInstructions += shortestLength
                } else {
                    // make sure pattern has at least all the unique characters to start
                    val minStartPattern = findMinStartPattern(barcode, uniqueChars)
                    var pattern = minStartPattern
                    while (!isValidPattern(barcode, pattern)) {
                        // increase the pattern by one more character
                        pattern += barcode.substring(pattern.lastIndex, pattern.lastIndex + 1)
                        println("Next pattern to try: $pattern")
                    }
                    val substringLength = pattern.length
                    totalInstructions += substringLength
                }
            }
        }
        return totalInstructions
    }

    /**
     * Márton's 2nd solution from the Day 4 YouTube video
     */
    fun instructionsFor(barcode: String): Int {
        lengths@ for (length in 1..barcode.length) {
            for (offset in 0..length) {
                var char = ILLEGIBLE_COLOR
                for (i in offset until barcode.length step length) {
                    when {
                        /* We can ignore this */
                        barcode[i] == ILLEGIBLE_COLOR -> {}
                        /* Matches current plan */
                        barcode[i] == char -> {}
                        /* We need to set this char */
                        char == ILLEGIBLE_COLOR -> {
                            char = barcode[i]
                        }
                        /* We have a clash, doesn't work */
                        else -> {
                            continue@lengths
                        }
                    }
                }
            }
            return length
        }
        error("This should never happen")
    }

    fun part1(input: List<String>): Int = input.sumOf(::instructionsFor)

    fun part2(input: List<String>): Int = part1(listOf(input.joinToString("")))

    // Test if implementation meets criteria from the description, like:
    check(
        part1(
            listOf("rgbrgbrgbr")
        ) == 3
    )

    check(
        part1(
            listOf("?rv")
        ) == 2
    )

    check(
        part1(
            listOf("o??v???y")
        ) == 5
    )

    check(
        part1(
            listOf("??bg?v??")
        ) == 4
    )

    check(
        part1(
            listOf("??b?????")
        ) == 1
    )

    check(
        part1(
            listOf("???")
        ) == 1
    )

    check(
        part1(
            listOf(
                "rgbrgbrgbr",
                "?rv",
                "o??v???y",
                "??bg?v??",
                "??b?????",
                "???"
            )
        ) == (3 + 2 + 5 + 4 + 1 + 1)
    )

    // Or read a large test input from the `src/Day04_test.txt` file:
    // val testInput = readInput("Day04_test")
    // check(part1(testInput) == )

    // Read the input from the `src/Day04.txt` file.
    val input = readInput("Day04")

    measureTime {
        part1(input).println()
    }.let(::println)

    measureTime {
        part2(input).println()
    }.let(::println)

    check(
        part1Mine(
            listOf("rgbrgbrgbr")
        ) == 3
    )

    check(
        part1Mine(
            listOf("??b?????")
        ) == 1
    )

    check(
        part1Mine(
            listOf("???")
        ) == 1
    )
}