package graph

class BellmanFord {
    /**
     * Finds the shortest path from a source node to all other nodes in a graph.
     *
     * @param n Total number of nodes (labeled 0 to n - 1)
     * @param edges Array of edges where each element is [from, to, weight]
     * @param src The source starting node
     * @return An IntArray of minimum distances, or null if a negative-weight cycle is detected.
     */
    fun shortestPath(n: Int, edges: Array<IntArray>, src: Int): IntArray? {
        // 1. Initialize distances from src to all other nodes as infinity
        val dist = IntArray(n) { Int.MAX_VALUE }
        dist[src] = 0

        // 2. Relax all edges |V| - 1 times (where |V| is n)
        for (i in 0 until n - 1) {
            var updated = false

            for (edge in edges) {
                val u = edge[0]
                val v = edge[1]
                val weight = edge[2]

                // If node 'u' is reachable and we found a shorter path to 'v' through 'u'
                if (dist[u] != Int.MAX_VALUE && dist[u] + weight < dist[v]) {
                    dist[v] = dist[u] + weight
                    updated = true
                }
            }

            // Optimization: If no distances were updated in this pass,
            // the shortest paths have already converged. We can exit early.
            if (!updated) break
        }

        // 3. Check for negative-weight cycles
        // If an edge can still be relaxed after n - 1 iterations,
        // a negative cycle exists in the graph.
        for (edge in edges) {
            val u = edge[0]
            val v = edge[1]
            val weight = edge[2]

            if (dist[u] != Int.MAX_VALUE && dist[u] + weight < dist[v]) {
                // Negative cycle detected! Shortest path is undefined.
                return null
            }
        }

        return dist
    }
}