package solutions.`1293`

import java.util.LinkedList

class Solution {

    data class StepState(val steps: Int, val row: Int, val col: Int, val obsLeft: Int)
    val directions = arrayOf(intArrayOf(1, 0), intArrayOf(-1, 0), intArrayOf(0, 1), intArrayOf(0, -1))

    /**
     * Classic shortest path on a grid problem with obstacles
     */
    fun shortestPath(grid: Array<IntArray>, k: Int): Int {
        val queue = LinkedList<StepState>()
        val seen = mutableSetOf<StepState>()
        val rows = grid.size
        val cols = grid[0].size
        queue.addLast(StepState(0, 0, 0, k))

        while(queue.isNotEmpty()) {
            val current = queue.removeFirst()

            if (current.row == rows - 1 && current.col == cols - 1) {
                return current.steps
            }

            for (dir in directions) {
                val r = current.row + dir[0]
                val c = current.col + dir[1]
                if (r !in 0 until rows || c !in 0 until cols) continue

                val obsLeft = current.obsLeft - grid[r][c]
                if (obsLeft < 0) continue

                val nextState = StepState(current.steps + 1, r, c, obsLeft)
                if (nextState !in seen) {
                    queue.addLast(nextState)
                    seen.add(nextState)
                }
            }
        }

        return -1
    }
}