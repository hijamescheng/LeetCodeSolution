package solutions.`56`

import kotlin.math.max

class Solution {
    // First sort interval by start values
    // pop first the first interval to result
    // start iterating from the second interval till last one
    // each iteration compare current one with the last one in the result list
    fun merge(intervals: Array<IntArray>): Array<IntArray> {
        intervals.sortBy{ it[0] }
        val answer = mutableListOf<IntArray>()
        answer.add(intervals[0])
        for (i in 1 until intervals.size) {
            val current = intervals[i]
            val last = answer[answer.lastIndex]
            if (current[0] <= last[1]) {
                val newInterval = intArrayOf(last[0], max(current[1], last[1]))
                answer[answer.lastIndex] = newInterval
            } else {
                answer.add(current)
            }
        }

        return answer.toTypedArray()
    }
}