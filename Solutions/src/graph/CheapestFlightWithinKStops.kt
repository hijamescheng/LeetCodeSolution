package graph

import java.util.PriorityQueue

class CheapestFlightWithinKStops {

    /**
     *  Uses dijkstra algorithm to solve
     */
    fun findCheapestPrice(n: Int, flights: Array<IntArray>, src: Int, dst: Int, k: Int): Int {
        // Build adjacency list: from -> list of [to, price]
        val adj = mutableMapOf<Int, MutableList<IntArray>>()
        for (flight in flights) {
            adj.getOrPut(flight[0]) { mutableListOf() }.add(intArrayOf(flight[1], flight[2]))
        }

        // Priority queue storing Triples: (cost, current_city, stops_taken)
        // Min-heap ordered by cost ascending
        val pq = PriorityQueue<Triple<Int, Int, Int>>(compareBy { it.first })
        pq.offer(Triple(0, src, 0))

        // Track the minimum stops used to reach each city to prune redundant paths
        // city -> minimum stops recorded to reach it
        val minStops = mutableMapOf<Int, Int>()

        while (pq.isNotEmpty()) {
            val (cost, u, stops) = pq.poll()

            // If we reached the destination, return the cost (since Dijkstra guarantees minimum cost first)
            if (u == dst) return cost

            // If we've exceeded the allowed stops, we can't take outgoing flights from here
            if (stops > k) continue

            // Pruning: if we've already visited this city with fewer or equal stops at a lower/equal cost, skip.
            // Note: If our current stops are greater than or equal to recorded stops,
            // and our cost is higher, it's sub-optimal.
            if (minStops.containsKey(u) && minStops[u]!! < stops) {
                continue
            }
            minStops[u] = stops

            // Explore neighbors
            val neighbors = adj[u] ?: continue
            for (neighbor in neighbors) {
                val v = neighbor[0]
                val price = neighbor[1]

                // Push next state with +1 stop
                pq.offer(Triple(cost + price, v, stops + 1))
            }
        }

        return -1
    }
}