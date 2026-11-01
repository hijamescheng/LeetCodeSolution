package binarySearch

class Search2DMatrix {
    // Start from bottom - left corner of the matrix, if the value is greater than our target
    // move up till target is grater than the first value of ith row, we then scan the row to find our target
    // Time complexity O(row + col)
    // Space complexity O(1)
    fun searchMatrix(matrix: Array<IntArray>, target: Int): Boolean {
        var col = 0
        var row = matrix.size - 1
        while (col >= 0 && col < matrix[0].size && row >= 0 && row < matrix.size) {
            if (matrix[row][col] > target) {
                row--
            } else if (matrix[row][col] < target) {
                col++
            } else {
                return true
            }
        }
        return false
    }
}