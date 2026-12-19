/**
 * 152. Maximum Product Subarray
 * Medium
 * Topics
 * premium lock icon
 * Companies
 * Given an integer array nums, find a subarray that has the largest product, and return the product.
 *
 * The test cases are generated so that the answer will fit in a 32-bit integer.
 *
 * Note that the product of an array with a single element is the value of that element.
 *
 * Example 1:
 *
 * Input:
 *  nums = [2,3,-2,4]
 * Output: 6
 * Explanation: [2,3] has the largest product 6.
 * Example 2:
 *
 * Input: nums = [-2,0,-1]
 * Output: 0
 * Explanation: The result cannot be 2, because [-2,-1] is not a subarray.
 *
 *
 * Constraints:
 *
 * 1 <= nums.length <= 2 * 104
 * -10 <= nums[i] <= 10
 * The product of any subarray of nums is guaranteed to fit in a 32-bit integer.
 *
 * */

fun main() {
    println(maxProduct(intArrayOf(2, 3, -2, 4)))
    println(maxProduct(intArrayOf(-2, 0, -1)))
    println(maxProduct(intArrayOf(-3, -1, -1)))
    println(maxProduct(intArrayOf(3, -1, 4)))
    println(maxProduct(intArrayOf(2, -5, -2, -4, 3)))
    println(maxProduct(intArrayOf(-2)))
    println(maxProduct(intArrayOf(-1, 0, -2, 2)))
    println(maxProduct(intArrayOf(-3,0,1,-2)))
    println(maxProduct(intArrayOf(0,1,0)))
    println(maxProduct(intArrayOf(-1,-2,-3,0)))
}

private fun maxProduct(nums: IntArray): Int {
    var max = Int.MIN_VALUE
    var prefix = 1
    var suffix = 1

    for (i in nums.indices) {
        prefix *= nums[i]
        suffix *= nums[nums.size - 1 - i]
        max = maxOf(prefix, suffix, max)

        if (prefix == 0) prefix = 1
        if (suffix == 0) suffix = 1
    }

    return max
}

private fun maxProduct2(nums: IntArray): Int {
    fun maxProdInSegment(start: Int, end: Int): Int {
        var max = Int.MIN_VALUE
        var i = start
        var j = end
        var prod = 1

        while (i <= j) {
            prod *= nums[i++]
            max = maxOf(max, prod)
        }
        i = start
        prod = 1
        while (i <= j) {
            prod *= nums[j--]
            max = maxOf(max, prod)
        }

        return max
    }

    val zero = hashSetOf<Pair<Int, Int>>()
    var zeroIdx = 0
    for ((idx, num) in nums.withIndex()) {
        if (num == 0) {
            zero.add(zeroIdx to idx - 1)
            zeroIdx = idx + 1
        }
    }
    if (zeroIdx != 0) {
        zero.add(zeroIdx to nums.size - 1)
    }

    var max = if (zero.isNotEmpty()) 0 else nums[0]
    if (zero.isNotEmpty()) {
        for (p in zero) {
            max = maxOf(maxProdInSegment(p.first, p.second), max, 0)
        }
    } else {
        max = maxOf(maxProdInSegment(0, nums.size - 1))
    }

    return max
}

private fun maxProduct1(nums: IntArray): Int {
    var max = nums[0]
    var currMaxNeg: Int? = null
    var prod = 1
    for (i in 0 until nums.size) {
        if (nums[i] == 0) {
            prod = 1
            currMaxNeg = null
            max = maxOf(0, max)
        } else {
            prod *= nums[i]
            if (prod < 0) {
                max = maxOf(maxOf(prod, prod / (currMaxNeg ?: 1)), max)
                currMaxNeg = maxOf(prod, currMaxNeg ?: Int.MIN_VALUE)
            } else {
                max = maxOf(prod, max)
            }
        }

    }

    return max
}
