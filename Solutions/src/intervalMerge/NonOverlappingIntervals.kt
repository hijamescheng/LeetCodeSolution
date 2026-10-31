package intervalMerge

class NonOverlappingIntervals {

    // We want to sort the intervals by their END TIME first, because
    // we want to greedily pick the intervals that finishes earliest
    fun eraseOverlapIntervals(intervals: Array<IntArray>): Int {
        intervals.sortWith(compareBy<IntArray>{ it[1] }.thenBy{ it[0] })
        val result = mutableListOf<IntArray>()
        result.add(intervals[0])

        for (i in 1 until intervals.size) {
            val prev = result[result.lastIndex]
            val current = intervals[i]
            // overlap ans spanns wider than previous
            if (current[0] < prev[1] && current[1] >= prev[1]) continue
            result.add(current)
        }

        return intervals.size - result.size
    }
}