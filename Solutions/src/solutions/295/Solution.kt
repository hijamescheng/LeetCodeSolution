package solutions.`295`

import java.util.PriorityQueue

class MedianFinder {
    /**
     * This solution uses two heap to maintain the lower/left half and higher/right half of the sorted array
     */
    // stores the lower / left half of the sorted array
    val low = PriorityQueue<Int>(compareByDescending { it })
    // stores the higher / right half of the sorted array
    val high = PriorityQueue<Int>(compareBy { it })

    fun addNum(num: Int) {
        low.offer(num)
        // To maintain the ordering of the values
        high.offer(low.poll())
        // To maintain the size between low and high.
        if (high.size > low.size) {
            low.offer(high.poll())
        }
    }

    fun findMedian(): Double {
        return if (low.size > high.size) {
            low.peek().toDouble()
        } else {
            (low.peek() + high.peek().toDouble()) / 2
        }
    }
}