package graph

class BipartiteMatcher(
    private val uSize: Int,           // Number of nodes in set U
    private val vSize: Int,           // Number of nodes in set V
    private val adj: Array<List<Int>> // Adjacency list: maps each node in U to connected nodes in V
) {
    // Tracks which node in U is currently matched to node v in V (-1 means unmatched)
    private val match = IntArray(vSize) { -1 }
    private val visited = BooleanArray(vSize)

    // DFS to find an augmenting path for node u
    private fun dfs(u: Int): Boolean {
        for (v in adj[u]) {
            if (!visited[v]) {
                visited[v] = true

                // If target v is unmatched, or if its current owner can find an alternative match
                if (match[v] < 0 || dfs(match[v])) {
                    match[v] = u
                    return true
                }
            }
        }
        return false
    }

    fun findMaximumMatching(): Int {
        var maxMatches = 0

        // Try to match every node in set U
        for (u in 0 until uSize) {
            visited.fill(false)
            if (dfs(u)) {
                maxMatches++
            }
        }

        return maxMatches
    }
}