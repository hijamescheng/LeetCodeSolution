package solutions.`2097`

import java.util.LinkedList

class Solution {
    fun validArrangement(pairs: Array<IntArray>): Array<IntArray> {
        val outDegree = mutableMapOf<Int, Int>()
        val inDegree = mutableMapOf<Int, Int>()
        val adj = mutableMapOf<Int, LinkedList<Int>>()

        // 1. Build adjacency list and track degrees dynamically (safe for values up to 10^9)
        for (pair in pairs) {
            val from = pair[0]
            val to = pair[1]
            adj.getOrPut(from) { LinkedList() }.addLast(to)
            outDegree[from] = outDegree.getOrDefault(from, 0) + 1
            inDegree[to] = inDegree.getOrDefault(to, 0) + 1
        }

        // Solutions.2. Find the correct start node (Eulerian Path rule: Out - In == 1)
        var startNode = pairs[0][0]
        for (node in outDegree.keys) {
            if (outDegree.getOrDefault(node, 0) - inDegree.getOrDefault(node, 0) == 1) {
                startNode = node
                break
            }
        }

        // Solutions.3. Hierholzer's Algorithm via Post-Order DFS
        val result = LinkedList<Int>()
        fun dfs(curr: Int) {
            val destinations = adj[curr]
            // Drain all outgoing edges completely
            while (!destinations.isNullOrEmpty()) {
                val next = destinations.removeFirst()
                dfs(next)
            }
            result.addFirst(curr)
        }

        dfs(startNode)
        // Solutions.4. Convert the final node sequence back into an array of pairs
        val list = mutableListOf<IntArray>()
        val iterator = result.iterator()
        if (iterator.hasNext()) {
            var prev = iterator.next()
            while (iterator.hasNext()) {
                val curr = iterator.next()
                list.add(intArrayOf(prev, curr))
                prev = curr
            }
        }

        return list.toTypedArray()
    }
}