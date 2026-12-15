/**
 * 54. Spiral Matrix
 * Medium
 * Topics
 * premium lock icon
 * Companies
 * Hint
 * Given an m x n matrix, return all elements of the matrix in spiral order.
 *
 *
 *
 * Example 1:
 *
 *
 * Input: matrix = [[1,2,3],[4,5,6],[7,8,9]]
 * Output: [1,2,3,6,9,8,7,4,5]
 * Example 2:
 *
 *
 * Input: matrix = [[1,2,3,4],[5,6,7,8],[9,10,11,12]]
 * Output: [1,2,3,4,8,12,11,10,9,5,6,7]
 *
 *
 * Constraints:
 *
 * m == matrix.length
 * n == matrix[i].length
 * 1 <= m, n <= 10
 * -100 <= matrix[i][j] <= 100
 * */

fun main() {
    spiralOrder(
        arrayOf(
            intArrayOf(1,2,3),
            intArrayOf(4,5,6),
            intArrayOf(7,8,9),
        )
    ).printList()

    spiralOrder(
        arrayOf(
            intArrayOf(1,2,3, 4),
            intArrayOf(5,6, 7, 8),
            intArrayOf(9, 10, 11, 12),
        )
    ).printList()
}

private fun spiralOrder(matrix: Array<IntArray>): List<Int> {
    var top = 0
    var left = 0
    var bottom = matrix.size - 1
    var right = matrix[0].size - 1
    var res = arrayListOf<Int>()

    while (top <= bottom && right >= left) {
        for (col in left..right) {
            res.add(matrix[top][col])
        }
        top++

        for (row in top..bottom) {
            res.add(matrix[row][right])
        }
        right--

        if (top <= bottom) {
            for (col in right downTo left) {
                res.add(matrix[bottom][col])
            }
            bottom--
        }

        if (left <= right) {
            for (row in bottom downTo top) {
                res.add(matrix[row][left])
            }
            left++
        }

    }

    return res
}