package intervalMerge

import kotlin.math.max
import kotlin.math.min

class InsertInterval {
    fun insert(intervals: Array<IntArray>, newInterval: IntArray): Array<IntArray> {
        val answer = mutableListOf<IntArray>()
        var i = 0
        // Filter out all the intervals before our new interval
        while (i < intervals.size && intervals[i][1] < newInterval[0]) {
            answer.add(intervals[i])
            i ++
        }

        // Merge all the intervals that overlaps with target one
        while (i < intervals.size && intervals[i][0] <= newInterval[1]) {
            newInterval[0] = min(newInterval[0], intervals[i][0])
            newInterval[1] = max(newInterval[1], intervals[i][1])
            i ++
        }
        answer.add(newInterval)

        // We left with all the intervals that after our target interval and does not overlap
        while (i < intervals.size) {
            answer.add(intervals[i])
            i ++
        }

        return answer.toTypedArray()
    }
}