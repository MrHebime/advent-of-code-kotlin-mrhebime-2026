import kotlin.time.measureTime

const val TREE = '#'

fun findAllTrees(input: List<String>): List<Pair<Int, Int>> {
    val trees = mutableListOf<Pair<Int, Int>>()

    for ((i, row) in input.withIndex()) {
        for ((j, col) in row.toCharArray().withIndex()) {
            if (TREE == col) {
                // println("Tree ($TREE) found at ($i, $j)")
                trees.add(Pair(i, j))
            }
        }
    }
    return trees
}

/**
 * I solved part1 on my own before watching the Day 3 YouTube video
 * - I can assume the first 2 points are on the same row
 * - A square has 4 sides of equal length
 * - Then I calculate the length (column difference) between them
 * - I know bottom left will have the same col value as top left
 * - I know bottom right will have the same col value as top right
 * - The bottom left row value will be (top left row value - length)
 * - The bottom right row value will be (top right row value - length)
 *
 * I solved part 2 on my own before watching the Day 3 YouTube video
 * - The sides of the squares become the hypotenuses of right triangles
 * - The sides of the right triangles represent the column difference and row difference between 2 points
 * - By drawing the square and the triangles, you can see the equivalent angles
 * - Going clockwise, Tree 1, Tree 2, Tree 3, Tree 4 form the square
 * - The column difference between Tree 1 and Tree 2 will be the same as:
 *   - The column difference between Tree 3 and Tree 4
 *   - The row difference between Tree 1 and Tree 4
 *   - The row difference between Tree 2 and Tree 3
 * - The row difference between Tree 1 and Tree 2 will be the same as:
 *   - The row difference Tree 3 and Tree 4
 *   - The column difference between Tree 1 and Tree 4
 *   - The column difference between Tree 2 and Tree 3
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
                        // println("Square found at: ")
                        // println(" - Top left: ${trees[i].first}, ${trees[i].second}")
                        // println(" - Top right: ${trees[j].first}, ${trees[j].second}")
                        // println(" - Bottom left: ${expectedBottomLeft.first}, ${expectedBottomLeft.second}")
                        // println(" - Bottom right: ${expectedBottomRight.first}, ${expectedBottomRight.second}")
                    }
                }
            }
        }

        return numOfSquares
    }

    fun part2(input: List<String>): Int {

        val trees = findAllTrees(input)

        var numOfSquares = 0
        for ((i, _) in trees.withIndex()) {
            for (j in i + 1 until trees.size) {
                // Check that the 2nd tree is to the right of the 1st tree
                // so that we don't count the same square twice
                if (trees[j].second > trees[i].second) {
                    // Calculate the side length of the square
                    val rowDiff = trees[j].first - trees[i].first
                    val colDiff = trees[j].second - trees[i].second
                    // Make a right triangle
                    // A^2 + B^2 = C^2
                    // Length^2 = rowDiff^2 + colDiff^2
                    // A square has 4 equal sides so we can predict
                    // where the bottom left and bottom right corners would be
                    val expectedBottomLeft = Pair(trees[i].first - colDiff, trees[i].second + rowDiff)
                    val expectedBottomRight = Pair(trees[j].first - colDiff, trees[j].second + rowDiff)
                    // If we find both the expected bottom left and bottom right corners in the list of trees
                    // then we've found a square
                    if (trees.containsAll(listOf(expectedBottomLeft, expectedBottomRight))
                    ) {
                        numOfSquares++
                        // println("Square found at: ")
                        // println(" - Top left: ${trees[i].first}, ${trees[i].second}")
                        // println(" - Top right: ${trees[j].first}, ${trees[j].second}")
                        // println(" - Bottom left: ${expectedBottomLeft.first}, ${expectedBottomLeft.second}")
                        // println(" - Bottom right: ${expectedBottomRight.first}, ${expectedBottomRight.second}")
                    }
                }
            }
        }

        return numOfSquares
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
    measureTime {
        part1(input).println()
    }.let(::println)

    measureTime {
        part2(input).println()
    }.let(::println)
}