package graph

import java.util.LinkedList

class CheckBipartiteGraph {
    /**
     * The ideal is to paint each node with color white 0 or black 1
     * if two neighbouring node end up have the same color, it is not a bipartite graph
     * to do that:
     * - iterate each node in the graph, for each node we perform BFS starting from it
     * - we also keep track of the color we have already painted on each node so we dont paint it again
     * - we paint neigbouring node's with the opposite color of the current node, if we ever find a neighbouring
     *   node has already been painted and has the same color of the current node, this is not a bipartite graph
     *
     *   This algorithm has a time complexity of O(V + E) and space complexity of O(V) 
     */
    fun isBipartite(graph: Array<IntArray>): Boolean {
        val n = graph.size
        val colorOfNode = IntArray(graph.size) { -1 }
        val queue = LinkedList<Int>()

        for (i in 0 until n) {
            if (colorOfNode[i] != -1) continue
            colorOfNode[i] = 1
            queue.addLast(i)

            while (queue.isNotEmpty()) {
                val current = queue.removeFirst()

                for (neighbour in graph[current]) {
                    if (colorOfNode[neighbour] == -1) {
                        colorOfNode[neighbour] = 1 xor colorOfNode[current]
                        queue.addLast(neighbour)
                    } else if (colorOfNode[neighbour] == colorOfNode[current]) {
                        return false
                    }
                }
            }
        }

        return true
    }
}