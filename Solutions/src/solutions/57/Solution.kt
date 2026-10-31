package solutions.`57`

import kotlin.math.max
import kotlin.math.min

class Solution {
    // If two intervals are considered intersect then
    // s1 <= e2 && s2 <= e1
    fun insert(intervals: Array<IntArray>, newInterval: IntArray): Array<IntArray> {
        val answer = mutableListOf<IntArray>()
        var i = 0
        while (i < intervals.size && intervals[i][1] < newInterval[0]) {
            answer.add(intervals[i])
            i ++
        }

        while (i < intervals.size && newInterval[1] >= intervals[i][0]) {
            newInterval[0] = min(newInterval[0], intervals[i][0])
            newInterval[1] = max(newInterval[1], intervals[i][1])
            i ++
        }
        answer.add(newInterval)

        while (i < intervals.size) {
            answer.add(intervals[i])
            i ++
        }

        return answer.toTypedArray()
    }
}