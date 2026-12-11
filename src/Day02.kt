import java.util.PriorityQueue
import kotlin.time.measureTime

/**
 * The waypoints appear in a repeating pattern of six colors:
 * red (r),
 * orange (o),
 * yellow (y),
 * green (g),
 * blue (b),
 * and violet (v).
 * The robot starts at a red waypoint.
 */
const val PATTERN = "roygbv"

fun calcDistance(startWaypoint: Char, nextWaypoint: Char): Int {
    val startIndex = PATTERN.indexOf(startWaypoint)
    val nextIndex = PATTERN.indexOf(nextWaypoint)

    val distance = if (nextIndex > startIndex) {
        nextIndex - startIndex
    } else if (nextIndex < startIndex) {
        nextIndex + (PATTERN.length - startIndex)
    } else {
        PATTERN.length
    }
    return distance
}

fun bubbleSortByDistanceToStartWaypoint(waypoints: CharArray, startWaypoint: Char) {
    for ((i, element) in waypoints.withIndex()) {
        for (j in i + 1 until waypoints.size) {
            val distanceI = calcDistance(startWaypoint, element)
            val distanceJ = calcDistance(startWaypoint, waypoints[j])
            if (distanceI < distanceJ) {
                val temp = waypoints[j]
                waypoints[j] = element
                waypoints[i] = temp
            }
        }
    }
}

/**
 * For part1, I watched Maia's solution for part 1 in the Day 2 YouTube video
 * For part2, I solved by myself using bubble sort before watching the rest of the Day 2 YouTube video
 * Then for part2PriorityQueue, I solved by myself using a PriorityQueue with a comparator that checks the distance from the starting waypoint
 */
fun main() {
    fun part1(input: List<String>): Int {
        var totalDistance = 0

        // The robot starts at a red waypoint
        var startWaypoint = 'r'

        for (nextWaypoint in input.first()) {
            totalDistance += calcDistance(startWaypoint, nextWaypoint)

            // The current next waypoint will become the new start waypoint
            startWaypoint = nextWaypoint
        }
        return totalDistance
    }

    fun part2(input: List<String>): Int {
        // The robot starts at a red waypoint
        val startWaypoint = 'r'

        val waypoints = input.first().toCharArray()

        bubbleSortByDistanceToStartWaypoint(waypoints, startWaypoint)

        return part1(listOf(waypoints.concatToString()))
    }

    fun part2PriorityQueue(input: List<String>): Int {
        // The robot starts at a red waypoint
        val startWaypoint = 'r'

        val waypoints = input.first().toCharArray()

        val pq = PriorityQueue<Char>(compareByDescending { calcDistance(startWaypoint, it) }).apply {
            addAll(waypoints.toList())
        }

        val sortedWaypoints = generateSequence { pq.poll() }.toList().toCharArray()

        return part1(listOf(sortedWaypoints.concatToString()))
    }

    // Test if implementation meets criteria from the description, like:
    check(part1(listOf("roygbv")) == 11)

    // r to r is 6: r -> ogybvr
    // r to o is 1: r -> o
    // o to y is 1: o -> y
    // y to g is 1: y -> g
    // g to b is 1: g -> b
    // b to v is 1: b -> v

    check(part1(listOf("vbgyor")) == 30)

    // r to v is 5: r -> oygbv
    // v to b is 5 : v -> roygb
    // b to g is 5: b -> vroyg
    // g to y is 5: g -> bvroy
    // y to o is 5: y -> gbvro
    // o to r is 5: o -> ygbvr

    check(part1(listOf("vvvvvv")) == 35)

    // r to v is 5: r -> oygbv
    // v to v is 6: v -> roygbv
    // v to v is 6: v -> roygbv
    // v to v is 6: v -> roygbv
    // v to v is 6: v -> roygbv
    // v to v is 6: v -> roygbv

    // Or read a large test input from the `src/Day02_test.txt` file:
    //  val testInput = readInput("Day02_test")
    //  check(part1(testInput) == 1)

    check(part2(listOf("vrvbvg")) == 33)
    check(part2(listOf("groovyyoyo")) == 55)
    check(part2(listOf("roygbvroygbvroygbv")) == 103)

    check(part2PriorityQueue(listOf("vrvbvg")) == 33)
    check(part2PriorityQueue(listOf("groovyyoyo")) == 55)
    check(part2PriorityQueue(listOf("roygbvroygbvroygbv")) == 103)

    // Read the input from the `src/Day02.txt` file.
    val input = readInput("Day02")

    measureTime {
        part1(input).println()
    }.let(::println)

    measureTime {
        part2(input).println()
    }.let(::println)

    measureTime {
        part2PriorityQueue(input).println()
    }.let(::println)
}

