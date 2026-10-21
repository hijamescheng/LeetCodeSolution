package graph

import java.util.LinkedList

class CheckBipartiteGraph {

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