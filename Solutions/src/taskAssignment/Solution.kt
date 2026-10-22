package taskAssignment

import java.util.PriorityQueue

/**
 * Priority queue is the ideal data structure to solve parallel-task assignment questions
 */
fun totalWaitTime(n: Int, m: Int, times: List<Int>): Int {
    // There are more agents than customers
    if (n > m) {
        return 0
    }

    // Min-heap ordered by endTime (first), then agent index (second)
    val pq = PriorityQueue<Pair<Int, Int>>(compareBy({ it.first }, { it.second }))

    for (i in times.indices) { // O(n log n)
        pq.offer(Pair(0, i))
    }

    for (i in 1..m) { // m * log(n)
        val curr = pq.poll()
        val endTime = curr.first
        val index = curr.second

        pq.offer(Pair(endTime + times[index], index))
    }

    return pq.peek()!!.first
}

fun main() {
    println(totalWaitTime(2, 4, listOf(4, 5)))
}

fun mostBooked(n: Int, meetings: Array<IntArray>): Int {
    val roomCount = IntArray(n)

}