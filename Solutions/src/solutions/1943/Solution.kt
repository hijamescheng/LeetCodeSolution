package solutions.`1943`

import java.util.TreeMap

class Solution {
    /**
     * Use line sweep technique to solve this problem
     * - We use a tree map for fast access a time stamp and it will automatically sort the items
     * - after we have grouped all the events and their color values together
     * - we iterate the tree map and collect the intervals by
     * - keeping track of the prev time stamp and a running sum of colors
     */
    fun splitPainting(segments: Array<IntArray>): List<List<Long>> {
        val map = TreeMap<Long, Long>()
        for (segment in segments) {
            val start = segment[0].toLong()
            val end = segment[1].toLong()
            val color = segment[2].toLong()
            map[start] = map.getOrDefault(start, 0L) + color
            map[end] = map.getOrDefault(end, 0L) - color
        }

        val result = mutableListOf<MutableList<Long>>()
        var prev = -1L
        var colorSum = 0L
        for ((time, color) in map) {
            if (prev != -1L && colorSum > 0L) {
                result.add(mutableListOf(prev, time, colorSum))
            }
            prev = time
            colorSum += color
        }

        return result
    }
}