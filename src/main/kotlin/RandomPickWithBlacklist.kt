/**
 *710. Random Pick with Blacklist
 * Hard
 * Topics
 * premium lock icon
 * Companies
 * You are given an integer n and an array of unique integers blacklist. Design an algorithm to pick a random integer in the range [0, n - 1] that is not in blacklist. Any integer that is in the mentioned range and not in blacklist should be equally likely to be returned.
 *
 * Optimize your algorithm such that it minimizes the number of calls to the built-in random function of your language.
 *
 * Implement the Solution class:
 *
 * Solution(int n, int[] blacklist) Initializes the object with the integer n and the blacklisted integers blacklist.
 * int pick() Returns a random integer in the range [0, n - 1] and not in blacklist.
 *
 *
 * Example 1:
 *
 * Input
 * ["Solution", "pick", "pick", "pick", "pick", "pick", "pick", "pick"]
 * [[7, [2, 3, 5]], [], [], [], [], [], [], []]
 * Output
 * [null, 0, 4, 1, 6, 1, 0, 4]
 *
 * Explanation
 * Solution solution = new Solution(7, [2, 3, 5]);
 * solution.pick(); // return 0, any integer from [0,1,4,6] should be ok. Note that for every call of pick,
 *                  // 0, 1, 4, and 6 must be equally likely to be returned (i.e., with probability 1/4).
 * solution.pick(); // return 4
 * solution.pick(); // return 1
 * solution.pick(); // return 6
 * solution.pick(); // return 1
 * solution.pick(); // return 0
 * solution.pick(); // return 4
 *
 *
 * Constraints:
 *
 * 1 <= n <= 109
 * 0 <= blacklist.length <= min(105, n - 1)
 * 0 <= blacklist[i] < n
 * All the values of blacklist are unique.
 * At most 2 * 104 calls will be made to pick.
 * */
import kotlin.random.Random

fun main() {
    val testCases: List<Pair<Int, IntArray>> = listOf(
        7 to intArrayOf(2, 3, 5),
        4 to intArrayOf(),
        1 to intArrayOf(),
        5 to intArrayOf(0, 1, 3, 4),
        5 to intArrayOf(3, 4),
        6 to intArrayOf(0, 1, 2),
        6 to intArrayOf(0, 2, 4, 5),
        1_000_000_000 to intArrayOf(0, 1, 500_000_000, 999_999_998, 999_999_999)
    )

    for ((idx, case) in testCases.withIndex()) {
        val (n, blacklist) = case
        val sol = Solution(n, blacklist)
        val picks = List(5) { sol.pick() }
        println("Case ${idx + 1} (n=$n, blacklist=${blacklist.contentToString()}): picks=$picks")
    }
}


class Solution(n: Int, blacklist: IntArray) {
    private val mapped = HashMap<Int, Int>()
    private val validCount: Int

    init {
        val banned = HashSet<Int>(blacklist.size)
        for (b in blacklist) {
            if (b in 0 until n) {
                banned.add(b)
            }
        }
        validCount = n - banned.size
        var valid = n - 1
        for (b in blacklist) {
            if (b < validCount) {
                while (banned.contains(valid)) {
                    valid--
                }

                mapped[b] = valid
                valid--
            }
        }
    }


    fun pick(): Int {
        val r = Random.nextInt(validCount)
        return mapped[r] ?: r
    }

}