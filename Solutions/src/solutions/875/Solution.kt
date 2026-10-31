package solutions.`875`

import java.util.PriorityQueue
import kotlin.math.abs
import kotlin.math.max

class Solution {
    fun minEatingSpeed(piles: IntArray, h: Int): Int {
        var max = 0
        for (i in piles) {
            max = max(max, i)
        }

        var left = 1
        var right = max

        while (left < right) {
            val mid = left + (right - left) / 2
            when {
                canFinish(piles, mid) <= h -> {
                    right = mid
                }
                else -> {
                    left = mid + 1
                }
            }
        }

        return right
    }

    fun canFinish(piles: IntArray, k: Int): Int {
        var hours = 0
        for (p in piles) {
            hours += Math.ceil(p.toDouble() / k).toInt()
        }
        return hours
    }
}

fun minimumEffortPath(heights: Array<IntArray>): Int {
    val rows = heights.size
    val cols = heights[0].size
    val effors = Array(rows) { IntArray(cols) { Int.MAX_VALUE }}
    effors[0][0]
    // index to effort
    val pq = PriorityQueue<Pair<Int, Int>>(compareBy { it.second })
    pq.offer(0 to 0)

    val directions = arrayOf(intArrayOf(1, 0), intArrayOf(-1, 0), intArrayOf(0, 1), intArrayOf(0, -1))
    while(pq.isNotEmpty()) {
        val current = pq.poll()
        val row = current.first / rows
        val col = current.first % rows

        if (row == rows-1 && col == cols - 1) return current.second

        for (dir in directions) {
            val neibourRow = row + dir[0]
            val neibourCol = col + dir[1]
            if (neibourRow !in 0 until rows || neibourCol !in 0 until cols) continue
            val newWeight = current.second + abs(heights[row][col] - heights[neibourRow][neibourCol])
            if (newWeight < effors[neibourRow][neibourCol]) {
                val neibourIndex = neibourRow * rows + neibourCol
                pq.offer(neibourIndex to newWeight)
                effors[neibourRow][neibourCol] = newWeight
            }
        }
    }

    return -1
}