package graph

/**
 * Kahn's algorithm (BFS) for topological sorting
 * Time complexity  O(V+E)
 * Space complexity O(V+E)
 */
class TopologicalSort {

    fun topologicalSort(
        n: Int,
        edges: Array<IntArray>
    ): List<Int> {
        val adj = Array(n) { mutableListOf<Int>() }
        val indegree = IntArray(n)
        
        // Build graph
        for ((from, to) in edges) {
            adj[from].add(to)
            indegree[to]++
        }

        val queue = ArrayDeque<Int>()

        // Start with nodes having no prerequisites
        for (i in 0 until n) {
            if (indegree[i] == 0) {
                queue.addLast(i)
            }
        }

        val result = mutableListOf<Int>()

        while (queue.isNotEmpty()) {
            val node = queue.removeFirst()
            result.add(node)

            for (next in adj[node]) {
                indegree[next]--

                if (indegree[next] == 0) {
                    queue.addLast(next)
                }
            }
        }

        // Cycle detected
        return if (result.size == n) result else emptyList()
    }
}