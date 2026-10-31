package intervalMerge

import kotlin.math.max
import kotlin.math.min

class MergeInterval {

    fun merge(intervals: Array<IntArray>): Array<IntArray> {
        intervals.sortBy{ it[0] }
        val result = mutableListOf<IntArray>()
        var prev = intervals[0]
        result.add(prev)

        for (i in 1 until intervals.size) {
            val interval = intervals[i]

            if (interval[0] in prev[0] .. prev[1]) {
                val newInterval = intArrayOf(min(prev[0], interval[0]), max(prev[1], interval[1]))
                result[result.lastIndex] = newInterval
            } else {
                result.add(interval)
            }

            prev = result[result.lastIndex]
        }

        return result.toTypedArray()
    }
}