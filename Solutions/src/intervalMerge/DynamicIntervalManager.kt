package intervalMerge

import java.util.TreeMap

class DynamicIntervalManager {
    // Stores intervals as key = start, value = end (half-open [start, end))
    private val map = TreeMap<Int, Int>()

    // Time complexity O(K Log N)
    fun insertRange(start: Int, end: Int) {
        var s = start
        var e = end

        // 1. Check if the interval immediately preceding 's' overlaps or touches
        val floorEntry = map.floorEntry(s)
        if (floorEntry != null && floorEntry.value >= s) {
            s = floorEntry.key
            e = maxOf(e, floorEntry.value)
        }

        // Solutions.2. Iterate through all subsequent intervals starting at or after 's'
        // and merge any that overlap or touch our expanded interval [s, e)
        val iterator = map.tailMap(s).entries.iterator()
        while (iterator.hasNext()) {
            val entry = iterator.next()
            // Since intervals are half-open, currStart <= e handles overlapping/touching ranges
            if (entry.key <= e) {
                e = maxOf(e, entry.value)
                iterator.remove() // Remove old overlapping interval
            } else {
                break // No more overlaps
            }
        }

        // Solutions.3. Insert the newly merged interval
        map[s] = e
    }

    // Time complexity O(Log N)
    fun query(point: Int): Boolean {
        // Find the interval that starts at or before the point
        val floorEntry = map.floorEntry(point)

        // Return true if the point falls strictly before the interval's end
        return floorEntry != null && point < floorEntry.value
    }
}