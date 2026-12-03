/**
 * 75. Sort Colors
 * Medium
 * Topics
 * premium lock icon
 * Companies
 * Hint
 * You are given an array nums with n objects colored red, white, or blue, sort them in-place so that objects of the
 * same color are adjacent, with the colors in the order red, white, and blue.
 *
 * We will use the integers 0, 1, and 2 to represent the color red, white, and blue, respectively.
 *
 * You must solve this problem without using the library's sort function.
 *
 *
 * */

fun main() {
    val arr1 = intArrayOf(2,0,2,1,1,0)
    sortColors(arr1)
    arr1.printArr()

    val arr2 = intArrayOf(2,0,1)
    sortColors(arr2)
    arr2.printArr()
}

private fun sortColors1(nums: IntArray): Unit {
    for (i in 1 until nums.size) {
        for (j in i downTo 1) {
            if (nums[j] < nums[j - 1]) {
                val tmp = nums[j]
                nums[j] = nums[j - 1]
                nums[j - 1] = tmp
            } else {
                break
            }
        }
    }
}

private fun sortColors2(nums: IntArray): Unit {
    for (i in nums.size - 1 downTo 0) {
        var swapped = false
        for (j in 0 until i) {
            if (nums[j] > nums[j+1]) {
                val tmp = nums[j]
                nums[j] = nums[j + 1]
                nums[j+1] = tmp
                swapped = true
            }
        }
        if (!swapped) break
    }
}

private fun sortColors(nums: IntArray): Unit {
    qsort(nums, 0, nums.size - 1)
}

private fun qsort(nums: IntArray, left: Int, right: Int) {
    if (left >= right) return

    var start = left
    var end = right
    val pivot = nums[left + (right - left) / 2]

    while (start <= end) {
        while (nums[start] < pivot) {
            start++
        }
        while (nums[end] > pivot) {
            end--
        }
        if (start <= end) {
            val temp = nums[start]
            nums[start] = nums[end]
            nums[end] = temp
            start++
            end--
        }
    }

    if (left < end) {
        qsort(nums, left, end)
    }
    if (start < right) {
        qsort(nums, start, right)
    }
}