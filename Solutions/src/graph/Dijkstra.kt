package graph

import java.util.PriorityQueue
import kotlin.math.max

class Dijkstra {

    /**
     * This is a classic Dijkstra algorithm used to find shortest path in a weighted graph
     * Time complexity O((V + E) log V)
     * Space complexity O(V + E)
     */
    fun networkDelayTime(times: Array<IntArray>, n: Int, k: Int): Int {
        val dist = IntArray(n + 1) { Int.MAX_VALUE }
        val pq = PriorityQueue<Pair<Int, Int>>(compareBy { it.first })
        val adj = Array(n + 1) { mutableListOf<Pair<Int, Int>>() }
        for (time in times) {
            adj[time[0]].add(time[1] to time[2])
        }
        dist[k] = 0
        pq.offer(dist[k] to k)

        while (pq.isNotEmpty()) {
            val current = pq.poll().second
            adj[current].forEach { pair ->
                val weight = pair.second
                val neighbour = pair.first
                if (dist[current] + weight < dist[neighbour]) {
                    dist[neighbour] = dist[current] + weight
                    pq.offer(dist[neighbour] to neighbour)
                }
            }
        }

        var maxTimeTravelled = -1
        for (i in 1 until dist.size) {
            if (dist[i] == Int.MAX_VALUE) return -1
            maxTimeTravelled = max(maxTimeTravelled, dist[i])
        }
        return maxTimeTravelled
    }
}

fun main() {
    val s = Dijkstra()
    val times = arrayOf(intArrayOf(1, 2, 1), intArrayOf(1, 3, 3), intArrayOf(2, 4, 5), intArrayOf(3, 4, 2))
    s.networkDelayTime(times, 4, 1)
}