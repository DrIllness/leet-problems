import java.util.TreeSet

/**
 *
 *354. Russian Doll Envelopes
 * Hard
 * Topics
 * premium lock icon
 * Companies
 * You are given a 2D array of integers envelopes where envelopes[i] = [wi, hi] represents the width and the height of an envelope.
 *
 * One envelope can fit into another if and only if both the width and height of one envelope are greater than the other envelope's width and height.
 *
 * Return the maximum number of envelopes you can Russian doll (i.e., put one inside the other).
 *
 * Note: You cannot rotate an envelope.
 *
 *
 *
 * Example 1:
 *
 * Input: envelopes = [[5,4],[6,4],[6,7],[2,3]]
 * Output: 3
 * Explanation: The maximum number of envelopes you can Russian doll is 3 ([2,3] => [5,4] => [6,7]).
 * Example 2:
 *
 * Input: envelopes = [[1,1],[1,1],[1,1]]
 * Output: 1
 *
 *
 * Constraints:
 *
 * 1 <= envelopes.length <= 105
 * envelopes[i].length == 2
 * 1 <= wi, hi <= 105
 *
 * Seen this question in a real interview before?
 * 1/6
 * Yes
 * No
 * Accepted
 * 318,831/829.7K
 * Acceptance Rate
 * 38.4%
 * */

fun main() {
    // 1. Sample cases
    assertEquals(
        3,
        maxEnvelopes(arrayOf(intArrayOf(4, 5), intArrayOf(6, 7), intArrayOf(2, 3))),
        "Strictly increasing chain"
    )
    assertEquals(
        3,
        maxEnvelopes(arrayOf(intArrayOf(5, 4), intArrayOf(6, 4), intArrayOf(6, 7), intArrayOf(2, 3))),
        "Equal width with different heights"
    )
    assertEquals(
        1,
        maxEnvelopes(arrayOf(intArrayOf(1, 1), intArrayOf(1, 1), intArrayOf(1, 1))),
        "All identical envelopes"
    )

    // 2. Edge cases
    assertEquals(0, maxEnvelopes(emptyArray()), "Empty input")
    assertEquals(1, maxEnvelopes(arrayOf(intArrayOf(42, 99))), "Single envelope")
    assertEquals(
        1,
        maxEnvelopes(arrayOf(intArrayOf(10, 1), intArrayOf(9, 2), intArrayOf(8, 3), intArrayOf(7, 4))),
        "Strictly decreasing widths and heights"
    )
    assertEquals(
        1,
        maxEnvelopes(arrayOf(intArrayOf(5, 1), intArrayOf(5, 2), intArrayOf(5, 3), intArrayOf(5, 4))),
        "All same width, increasing heights"
    )
    assertEquals(
        1,
        maxEnvelopes(arrayOf(intArrayOf(1, 5), intArrayOf(2, 5), intArrayOf(3, 5), intArrayOf(4, 5))),
        "Increasing widths, all same height"
    )

    // 3. Max constraint scale test (n = 100,000)
    val n = 100_000
    val largeInput = Array(n) { i -> intArrayOf(i + 1, i + 1) }
    val startNs = System.nanoTime()
    val largeResult = maxEnvelopes(largeInput)
    val elapsedMs = (System.nanoTime() - startNs) / 1_000_000.0
    assertEquals(n, largeResult, "Max size strictly increasing chain")
    println("n=$n completed in ${"%.2f".format(elapsedMs)} ms")

    println("All tests passed.")
}

private fun assertEquals(expected: Int, actual: Int, label: String) {
    check(expected == actual) {
        "Failed [$label]: expected $expected, got $actual"
    }
}

fun maxEnvelopes(envelopes: Array<IntArray>): Int {
    if (envelopes.isEmpty()) return 0

    envelopes.sortWith { a, b ->
        if (a[0] != b[0]) a[0].compareTo(b[0])
        else b[1].compareTo(a[1])
    }

    val tails = IntArray(envelopes.size)
    var size = 0

    for (env in envelopes) {
        val h = env[1]
        var left = 0
        var right = size

        while (left < right) {
            val mid = left + (right - left) / 2
            if (tails[mid] < h) {
                left = mid + 1
            } else {
                right = mid
            }
        }

        tails[left] = h
        if (left == size) {
            size++
        }
    }

    return size
}