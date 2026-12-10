/**
 * 283. Move Zeroes
 * Easy
 * Topics
 * premium lock icon
 * Companies
 * Hint
 * Given an integer array nums, move all 0's to the end of it while maintaining the relative order of the non-zero elements.
 *
 * Note that you must do this in-place without making a copy of the array.
 *
 *
 *
 * Example 1:
 *
 * Input: nums = [0,1,0,3,12]
 * Output: [1,3,12,0,0]
 * Example 2:
 *
 * Input: nums = [0]
 * Output: [0]
 *
 *
 * Constraints:
 *
 * 1 <= nums.length <= 104
 * -231 <= nums[i] <= 231 - 1
 *
 * */

fun main() {
    val arr1 = intArrayOf(0,1,0,3,12)
    moveZeroes(arr1)
    arr1.printArr()
}

private fun moveZeroes(nums: IntArray): Unit {
    var i = 0
    for (n in nums) {
        if (n != 0) {
            nums[i++] = n
        }
    }

    for (z in i until nums.size) {
        nums[z] = 0
    }
}

private fun moveZeroes1(nums: IntArray): Unit {
    if (nums.size == 1) return

    var z = 0
    var i: Int

    while (z < nums.size) {
        while (z < nums.size && nums[z] != 0) z++
        i = z
        while (i < nums.size && nums[i] == 0) i++

        if (i >= nums.size) break
        else {
            nums[z] = nums[i]
            nums[i] = 0
        }
    }

}