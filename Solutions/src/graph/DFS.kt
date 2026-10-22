package graph

/**
 * This function is used to find all path in a graph from [startNode]
 * this function assumes the graph does not have a circle
 * DFS with backtracking
 */
fun findAllPathsForNode(edges: Array<IntArray>, n: Int, startNode: Int): List<List<Int>> {
    val adj = Array(n) { mutableListOf<Int>() }

    // Build adjacency list
    for ((u, v) in edges) {
        adj[u].add(v)
    }

    val result = mutableListOf<List<Int>>()
    val path = mutableListOf<Int>()

    fun dfs(node: Int) {
        path.add(node)

        // Reached a leaf node
        if (adj[node].isEmpty()) {
            result.add(path.toList())
        } else {
            for (neighbor in adj[node]) {
                dfs(neighbor)
            }
        }

        // Backtrack
        path.removeAt(path.lastIndex)
    }

    dfs(startNode)
    return result
}

/**
 * This function works on graphs that have circle
 */
fun findAllPathsForNodeVariant(edges: Array<IntArray>, n: Int, startNode: Int): List<List<Int>> {
    val adj = Array(n) { mutableListOf<Int>() }

    // Build adjacency list
    for ((u, v) in edges) {
        adj[u].add(v)
    }

    val result = mutableListOf<List<Int>>()
    val path = mutableListOf<Int>()

    val visited = BooleanArray(n)

    fun dfs(node: Int) {
        visited[node] = true
        path.add(node)

        if (adj[node].isEmpty()) {
            result.add(path.toList())
        } else {
            for (neighbor in adj[node]) {
                if (!visited[neighbor]) {
                    dfs(neighbor)
                }
            }
        }

        path.removeAt(path.lastIndex)
        visited[node] = false
    }

    dfs(startNode)
    return result
}