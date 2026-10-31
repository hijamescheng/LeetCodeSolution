package solutions.`261`

class Solution {
    // For a graph to be valid these conditions needed to be checked
    // 1. [number of edges] = [number of nodes] - 1
    // Solutions.2. The graph has no circles
    // Solutions.3. All the nodes should be connected
    // Time & space complexity: O(V + E)
    fun validTree(n: Int, edges: Array<IntArray>): Boolean {
        // check the number of edges = number of nodes - 1
        if (edges.size != n - 1) return false
        val adj = MutableList(n) { mutableListOf<Int>() }
        for (edge in edges) {
            adj[edge[0]].add(edge[1])
            adj[edge[1]].add(edge[0])
        }
        // check if there are circles in the graph
        val visited = BooleanArray(n)
        fun hasCircle(node: Int, parent: Int): Boolean {
            visited[node] = true
            adj[node].forEach { neighbour ->
                if (!visited[neighbour]) {
                    if (hasCircle(neighbour, node)) return true
                } else if (neighbour != parent) {
                    return true
                }
            }
            return false
        }

        if(hasCircle(0, -1)) return false

        // check if all node have been visited, i.e the graph is connected
        return visited.all { it }
    }
}