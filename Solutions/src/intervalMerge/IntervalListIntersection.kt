package intervalMerge

import kotlin.math.max
import kotlin.math.min

class IntervalListIntersection {
    /**
     * how to find [Intersections] of two sorted intervals
     */
    fun intervalIntersection(firstList: Array<IntArray>, secondList: Array<IntArray>): Array<IntArray> {
        var first = 0
        var second = 0
        val result = mutableListOf<IntArray>()

        while (first < firstList.size && second < secondList.size) {
            val newInterval = intArrayOf(
                max(firstList[first][0], secondList[second][0]),
                min(firstList[first][1], secondList[second][1])
            )
            if (newInterval[0] <= newInterval[1]) {
                result.add(newInterval)
            }

            if (firstList[first][1] < secondList[second][1]) {
                first ++
            } else {
                second ++
            }
        }

        return result.toTypedArray()
    }
}