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
    println(maxProduct(intArrayOf(2,3,-2,4)))
    println(maxProduct(intArrayOf(-2,0,-1)))
    println(maxProduct(intArrayOf(-3,-1,-1)))
    println(maxProduct(intArrayOf(3,-1,4)))
    println(maxProduct(intArrayOf(2,-5,-2,-4,3)))
    println(maxProduct(intArrayOf(-2)))
    println(maxProduct(intArrayOf(-1,0,-2,2)))
}

private fun maxProduct(nums: IntArray): Int {
    var max = nums[0]
    var currMaxNeg: Int? = null
    var currMax = 1
    var prod = 1
    for (i in 0 until nums.size) {
        if (nums[i] == 0) {
            currMax = 1
            prod = 1
            currMaxNeg = null
            max = maxOf(0, max)
        } else {
            prod *= nums[i]
            max = maxOf(maxOf(prod, prod / currMax, prod / (currMaxNeg ?: 1)), max)
            if (prod < 0) {
                currMaxNeg = maxOf(prod, currMaxNeg ?: Int.MIN_VALUE)
            } else {
                currMax = maxOf(prod, currMax)
            }
        }

    }

    return max
}
