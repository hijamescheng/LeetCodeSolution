package graph

import util.Node

class CloneGraph {
    /**
     * This solution uses recursive DFS to clone a graph, the trick is to use
     * a map tp map visited node and their clones
     *
     * Time complexity O(V + E)
     * Space complexity O(N)
     */
    val map = mutableMapOf<Node, Node>()
    fun cloneGraph(node: Node?): Node? {
        if (node == null) return node
        if (map.containsKey(node)) return map[node]

        val clon = Node(node.`val`)
        map[node] = clon

        for (neighbor in node.neighbors) {
            clon.neighbors.add(cloneGraph(neighbor))
        }

        return clon
    }
}