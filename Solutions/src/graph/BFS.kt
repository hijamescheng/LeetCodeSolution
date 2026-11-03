package graph

import util.TreeNode
import java.util.LinkedList

class BFS {

    /**
     * BFS traversal to group all nodes of each level in a list
     */
    fun groupTreeNodesByLevel(root: TreeNode?): List<List<Int>> {
        if (root == null) return emptyList()
        val queue = LinkedList<TreeNode?>()
        queue.add(root)

        val result = mutableListOf<List<Int>>()
        while (queue.isNotEmpty()) {
            // The key is to snap-shot the queue at the start of each iteration
            val size = queue.size
            val levelList = mutableListOf<Int>()
            repeat(size) {
                val current = queue.removeFirst()
                levelList.add(current?.`val` ?: -1)
                queue.addLast(current?.left)
                queue.addLast(current?.right)
            }
            result.add(levelList)
        }

        return result
    }

    /**
     * Generic BFS traversal to collect all nodes of same level into a list.
     * the key difference is for generic graph, we need to use a visited set to track visited nodes.
     */
    fun groupNodesByLevel(startNode: Int, adj: Map<Int, List<Int>>): List<List<Int>> {
        val queue = LinkedList<Int>()
        val visited = mutableSetOf<Int>()
        val result = mutableListOf<List<Int>>()

        queue.addLast(startNode)
        visited.add(startNode)

        while (queue.isNotEmpty()) {
            val levelSize = queue.size
            val levelList = mutableListOf<Int>()

            repeat(levelSize) {
                val current = queue.removeFirst()
                levelList.add(current)
                for (neighbour in adj[current] ?: emptyList()) {
                    if (neighbour !in visited) {
                        queue.addLast(neighbour)
                    }
                }
            }

            result.add(levelList)
        }

        return result
    }
}