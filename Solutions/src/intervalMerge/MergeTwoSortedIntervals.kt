package intervalMerge

import kotlin.math.max

class MergeTwoSortedIntervals {
    fun mergeTwoIntervalLists(list1: Array<IntArray>, list2: Array<IntArray>): Array<IntArray> {
        val result = mutableListOf<IntArray>()
        var i = 0
        var j = 0

        // Helper to add/merge an interval into our result list
        fun addInterval(interval: IntArray) {
            if (result.isEmpty() || result.last()[1] < interval[0]) {
                result.add(interval) // No overlap, add as new
            } else {
                // Overlap: merge by extending the end time of the last interval
                result[result.lastIndex][1] = max(result.last()[1], interval[1])
            }
        }

        // Two-pointer merge of two sorted arrays
        while (i < list1.size && j < list2.size) {
            if (list1[i][0] < list2[j][0]) {
                addInterval(list1[i++])
            } else {
                addInterval(list2[j++])
            }
        }

        // Flush remaining elements from list1
        while (i < list1.size) {
            addInterval(list1[i++])
        }

        // Flush remaining elements from list2
        while (j < list2.size) {
            addInterval(list2[j++])
        }

        return result.toTypedArray()
    }
}