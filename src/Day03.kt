const val TREE = '#'

fun findAllTrees(input: List<String>): List<Pair<Int, Int>> {
    val trees = mutableListOf<Pair<Int, Int>>()

    for ((i, row) in input.withIndex()) {
        for ((j, col) in row.toCharArray().withIndex()) {
            if (TREE == col) {
                println("Tree ($TREE) found at ($i, $j)")
                trees.add(Pair(i, j))
            }
        }
    }
    return trees
}

/**
 * So far, I've solved part1 on my own before watching the Day 3 YouTube video
 * Maybe I can refine my solution
 * TODO: attempt part2
 *
 */
fun main() {
    fun part1(input: List<String>): Int {

        val trees = findAllTrees(input)

        var numOfSquares = 0
        for ((i, _) in trees.withIndex()) {
            for (j in i + 1 until trees.size) {
                // Check if 2 trees are in the same row
                // and that the 2nd tree is to the right of the 1st tree
                // so that we don't count the same square twice
                if (trees[i].first == trees[j].first && trees[j].second > trees[i].second) {
                    // Calculate the side length of the square
                    val length = trees[j].second - trees[i].second
                    // A square has 4 equal sides so we can predict
                    // where the bottom left and bottom right corners would be
                    val expectedBottomLeft = Pair(trees[i].first + length, trees[i].second)
                    val expectedBottomRight = Pair(trees[j].first + length, trees[j].second)
                    // If we find both the expected bottom left and bottom right corners in the list of trees
                    // then we've found a square
                    if (trees.containsAll(listOf(expectedBottomLeft, expectedBottomRight))
                    ) {
                        numOfSquares++
                        println("Square found at: ")
                        println(" - Top left: ${trees[i].first}, ${trees[i].second}")
                        println(" - Top right: ${trees[j].first}, ${trees[j].second}")
                        println(" - Bottom left: ${expectedBottomLeft.first}, ${expectedBottomLeft.second}")
                        println(" - Bottom right: ${expectedBottomRight.first}, ${expectedBottomRight.second}")
                    }
                }
            }
        }

        return numOfSquares
    }

    fun part2(input: List<String>): Int {
        return input.size
    }

    // Test if implementation meets criteria from the description, like:
    check(
        part1(
            listOf(
                "#...#",
                ".....",
                ".....",
                ".....",
                "#...#"
            )
        ) == 1
    )

    check(
        part1(
            listOf(
                ".#..#",
                ".....",
                ".....",
                ".#..#",
                "....."
            )
        ) == 1
    )

    check(
        part1(
            listOf(
                ".....",
                ".....",
                ".##..",
                ".##..",
                "....."
            )
        ) == 1
    )

    check(
        part1(
            listOf(
                "#.###",
                ".##.#",
                "##.##",
                ".#.#.",
                ".##.#",
            )
        ) == 1
    )

    check(
        part1(
            listOf(
                "#..#",
                ".##.",
                ".##.",
                "#..#"
            )
        ) == 2
    )

    check(
        part1(
            listOf(
                "#...#",
                ".....",
                "..#.#",
                ".....",
                "#.#.#"
            )
        ) == 2
    )

    check(
        part1(
            listOf(
                "#...#..",
                ".......",
                "..#...#",
                ".......",
                "#...#..",
                ".......",
                "..#...#"
            )
        ) == 2
    )

    check(
        part1(
            listOf(
                ".##..",
                ".##.#",
                ".....",
                "#.##.",
                "..##."
            )
        ) == 2
    )

    check(
        part1(
            listOf(
                "#.#.#",
                ".....",
                "#.#.#",
                ".....",
                "#.#.#"
            )
        ) == 5
    )

    check(
        part1(
            listOf(
                "#####",
                "#####",
                "#####",
                "#####",
                "#####",
            )
        ) == 30
    )


    // Or read a large test input from the `src/Day03_test.txt` file:
    // val testInput = readInput("Day03_test")
    // check(part1(testInput) == 1)

    check(
        part2(
            listOf(
                "#...#",
                ".....",
                ".....",
                ".....",
                "#...#"
            )
        ) == 1
    )

    check(
        part2(
            listOf(
                ".#...",
                "....#",
                ".....",
                "#....",
                "...#."
            )
        ) == 1
    )

    check(
        part2(
            listOf(
                "..#..",
                ".....",
                "#...#",
                ".....",
                "..#.."
            )
        ) == 1
    )

    check(
        part2(
            listOf(
                "....#..",
                ".......",
                "#......",
                ".......",
                "......#",
                ".......",
                "..#...."
            )
        ) == 1
    )

    check(
        part2(
            listOf(
                "#..#..#",
                ".......",
                ".......",
                "#..#..#",
                ".......",
                ".......",
                "#..#..#"
            )
        ) == 6
    )

    check(
        part2(
            listOf(
                "..#....",
                "....#..",
                ".#....#",
                "...#...",
                "#....#.",
                "..#....",
                "....#.."
            )
        ) == 6
    )

    check(
        part2(
            listOf(
                "#.###",
                ".##.#",
                "##.##",
                ".#.#.",
                ".##.#",
            )
        ) == 5
    )

    check(
        part2(
            listOf(
                "#######",
                "#######",
                "#######",
                "#######",
                "#######",
                "#######",
                "#######"
            )
        ) == 196
    )


    // Read the input from the `src/Day03.txt` file.
    val input = readInput("Day03")
    part1(input).println()
    part2(input).println()
}