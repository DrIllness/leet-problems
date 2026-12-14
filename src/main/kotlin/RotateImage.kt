/**
 *
 *48. Rotate Image
 * Medium
 * Topics
 * premium lock icon
 * Companies
 * You are given an n x n 2D matrix representing an image, rotate the image by 90 degrees (clockwise).
 *
 * You have to rotate the image in-place, which means you have to modify the input 2D matrix directly. DO NOT allocate another 2D matrix and do the rotation.
 *
 *
 *
 * Example 1:
 *
 *
 * Input: matrix = [[1,2,3],[4,5,6],[7,8,9]]
 * Output: [[7,4,1],[8,5,2],[9,6,3]]
 * Example 2:
 *
 *
 * Input: matrix = [[5,1,9,11],[2,4,8,10],[13,3,6,7],[15,14,12,16]]
 * Output: [[15,13,2,5],[14,3,4,1],[12,6,8,9],[16,7,10,11]]
 *
 *
 * Constraints:
 *
 * n == matrix.length == matrix[i].length
 * 1 <= n <= 20
 * -1000 <= matrix[i][j] <= 1000
 * */

fun main() {
    val m = arrayOf(
        intArrayOf(5,1,9,11),
        intArrayOf(2,4,8,10),
        intArrayOf(13,3,6,7),
        intArrayOf(15,14,12,16),
    )

    val m1 = arrayOf(
        intArrayOf(1, 2, 3),
        intArrayOf(4,5,6),
        intArrayOf(7,8,9),
    )

    for (arr in m) {
        arr.printArr()
    }
    println()

    rotate(m)
    for (arr in m) {
        arr.printArr()
    }
    println()

    rotate(m1)
    for (arr in m1) {
        arr.printArr()
    }
}

private fun rotate1(matrix: Array<IntArray>): Unit {
    val half = matrix.size / 2
    val lastIdx = matrix.size - 1

    val isEvenSize = matrix.size % 2 == 0
    for (h in 0 until half) {
        for (i in 0 until if (isEvenSize) half else half + 1) {
            val tmp1 = matrix[h][i]
            val tmp2 = matrix[i][lastIdx - h]
            val tmp3 = matrix[lastIdx - h][lastIdx - i]
            val tmp4 = matrix[lastIdx - i][h]

            matrix[i][lastIdx - h] = tmp1
            matrix[lastIdx - h][lastIdx - i] = tmp2
            matrix[lastIdx - i][h] = tmp3
            matrix[h][i] = tmp4
        }
    }
}

private fun rotate(matrix: Array<IntArray>): Unit {
    val n = matrix.size

    for (r in 0 until n) {
        for (c in r + 1 until n) {
            val tmp = matrix[r][c]
            matrix[r][c] = matrix[c][r]
            matrix[c][r] = tmp
        }
    }

    for (arr in matrix) {
        arr.reverse()
    }
}
