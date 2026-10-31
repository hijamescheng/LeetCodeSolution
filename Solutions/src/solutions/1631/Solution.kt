package solutions.`1631`

import java.util.PriorityQueue
import kotlin.math.abs
import kotlin.math.max

class Solution {
    fun minimumEffortPath(heights: Array<IntArray>): Int {
        val rows = heights.size
        val cols = heights[0].size
        if (rows == 1 && cols == 1) return 0

        val effors = Array(rows) { IntArray(cols) { Int.MAX_VALUE }}
        effors[0][0] = 0
        // index to effort
        val pq = PriorityQueue<Pair<Int, Int>>(compareBy { it.second })
        pq.offer(0 to 0)

        val directions = arrayOf(intArrayOf(1, 0), intArrayOf(-1, 0), intArrayOf(0, 1), intArrayOf(0, -1))
        while(pq.isNotEmpty()) {
            val current = pq.poll()
            val row = current.first / cols
            val col = current.first % cols

            for (dir in directions) {
                val neibourRow = row + dir[0]
                val neibourCol = col + dir[1]
                if (neibourRow !in 0 until rows || neibourCol !in 0 until cols) continue

                val newWeight = max(current.second, abs(heights[row][col] - heights[neibourRow][neibourCol]))

                if (newWeight < effors[neibourRow][neibourCol]) {
                    val neibourIndex = neibourRow * cols + neibourCol
                    pq.offer(neibourIndex to newWeight)
                    effors[neibourRow][neibourCol] = newWeight
                }
            }
        }

        return effors[rows-1][cols-1]
    }
}