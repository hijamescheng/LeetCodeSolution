package graph

import java.util.LinkedList

class ShortestPathWithObstacleElimination {
    /**
     * The intuition is to use a 3D array to store visited state -> r,c,k
     * represents for position r,c in the grid have we visited the position with k quota left
     *
     * Time complexity: O(M * N * K)
     * Space complexity: O(M * N * K)
     */
    class Solution {
        fun shortestPath(grid: Array<IntArray>, k: Int): Int {
            val rows = grid.size
            val cols = grid[0].size

            // Edge Case: If start is destination
            if (rows == 1 && cols == 1) return 0

            // Optimization: If k is large enough, the shortest path is the Manhattan distance
            // (rows - 1 + cols - 1 is the minimum steps required without any obstacle obstacles blocking)
            if (k >= rows + cols - 2) {
                return rows + cols - 2
            }

            // 3D boolean array: visited[row][col][remaining_k]
            val visited = Array(rows) { Array(cols) { BooleanArray(k + 1) } }

            // Queue storing quadruples: intArrayOf(row, col, remaining_k, steps)
            val queue = LinkedList<IntArray>()

            // Start state: (row 0, col 0, remaining k, steps 0)
            queue.add(intArrayOf(0, 0, k, 0))
            visited[0][0][k] = true

            val directions = arrayOf(
                intArrayOf(-1, 0), // Up
                intArrayOf(1, 0),  // Down
                intArrayOf(0, -1), // Left
                intArrayOf(0, 1)   // Right
            )

            while (queue.isNotEmpty()) {
                val (r, c, remK, steps) = queue.poll()

                for (dir in directions) {
                    val nextR = r + dir[0]
                    val nextC = c + dir[1]

                    // Check grid bounds
                    if (nextR in 0 until rows && nextC in 0 until cols) {

                        // Destination reached
                        if (nextR == rows - 1 && nextC == cols - 1) {
                            return steps + 1
                        }

                        val nextK = remK - grid[nextR][nextC]

                        // Valid move if we have enough quota and haven't visited this state
                        if (nextK >= 0 && !visited[nextR][nextC][nextK]) {
                            visited[nextR][nextC][nextK] = true
                            queue.add(intArrayOf(nextR, nextC, nextK, steps + 1))
                        }
                    }
                }
            }

            return -1
        }
    }
}