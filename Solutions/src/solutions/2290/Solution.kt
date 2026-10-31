package solutions.`2290`

import java.util.PriorityQueue

class Solution {

    data class Node(val row: Int, val col: Int, val weight: Int)

    /**
     * One should identify this question is a variation of shortest path on a 0-1 weight graph
     * we should use Dijistra's shortest path algorithm on this matrix to find the shorest path / weight
     * to reach row - 1 and cols - 1
     *
     * Time Complexity O((row * col) log (row * col))
     * Space Complexity O(row * col)
     */
    fun minimumObstacles(grid: Array<IntArray>): Int {
        val rows = grid.size
        val cols = grid[0].size
        val score = IntArray(rows * cols) { Int.MAX_VALUE }
        score[0] = 0

        val dirs = arrayOf(intArrayOf(1, 0), intArrayOf(-1, 0), intArrayOf(0, 1), intArrayOf(0, -1))
        val pq = PriorityQueue<Node>(compareBy { it.weight })
        pq.offer(Node(0, 0, 0))

        while (pq.isNotEmpty()) {
            val current = pq.poll()
            for (dir in dirs) {
                val i = current.row + dir[0]
                val j = current.col + dir[1]
                if (i !in 0 until rows || j !in 0 until cols) continue
                val indexOfCurrent = current.row * cols + current.col
                val neibour = i * cols + j
                val newWeight = score[indexOfCurrent] + grid[i][j]

                if (newWeight < score[neibour]) {
                    score[neibour] = newWeight
                    pq.offer(Node(i, j, newWeight))
                }
            }
        }

        return score[score.lastIndex]
    }
}