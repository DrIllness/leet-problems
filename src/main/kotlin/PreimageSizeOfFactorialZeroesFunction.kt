/**
 *
 * 793. Preimage Size of Factorial Zeroes Function
 * Hard
 * Topics
 * premium lock icon
 * Companies
 * Let f(x) be the number of zeroes at the end of x!. Recall that x! = 1 * 2 * 3 * ... * x and by convention, 0! = 1.
 *
 * For example, f(3) = 0 because 3! = 6 has no zeroes at the end, while f(11) = 2 because 11! = 39916800 has two zeroes at the end.
 * Given an integer k, return the number of non-negative integers x have the property that f(x) = k.
 *
 *
 *
 * Example 1:
 *
 * Input: k = 0
 * Output: 5
 * Explanation: 0!, 1!, 2!, 3!, and 4! end with k = 0 zeroes.
 * Example 2:
 *
 * Input: k = 5
 * Output: 0
 * Explanation: There is no x such that x! ends in k = 5 zeroes.
 * Example 3:
 *
 * Input: k = 3
 * Output: 5
 *
 *
 * Constraints:
 *
 * 0 <= k <= 109
 * */

fun main() {
    val tests = listOf(
        0 to 5,
        3 to 5,
        5 to 0,
        6 to 5,
        29 to 0,
        30 to 0,
        153 to 0,
        154 to 0,
        155 to 0,
        999_999_997 to 5,
        999_999_998 to 5,
        999_999_999 to 5,
        1_000_000_000 to 5
    )

    for ((k, expected) in tests) {
        val actual = preimageSizeFZF(k)
        check(actual == expected) { "Failed for k=$k: expected $expected, got $actual" }
    }
    println("All ${tests.size} tests passed.")
}

fun preimageSizeFZF(k: Int): Int {
    val target = k.toLong()

    fun calcFivesIn(x: Long): Long {
        var count = 0L
        var n = x
        while (n > 0) {
            n /= 5
            count += n
        }
        return count
    }

    fun hasAtLeastKZeroes(target: Long): Long {
        var low = 0L
        var high = Long.MAX_VALUE
        var res = high
        while (low < high) {
            val mid = low + (high - low) / 2
            if (calcFivesIn(mid) >= target) {
                res = mid
                high = mid
            } else {
                low = mid + 1
            }
        }
        return res
    }

    return (hasAtLeastKZeroes(target + 1) - hasAtLeastKZeroes(target)).toInt()
}
