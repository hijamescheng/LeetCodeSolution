package util

class Main {
    fun cloneGraph(node: Node?): Node? {
        if (node == null) return node
        val head = node
        val copy = Node(head.`val`)

        fun dfs(node: Node?, copy: Node?) {
            val neighbors = node?.neighbors ?: return
            for (neighbor in neighbors) {
                val copyOfNeighour = Node(neighbor?.`val` ?: 0)
                copy?.neighbors?.add(copyOfNeighour)
                dfs(neighbor, copyOfNeighour)
            }
        }

        dfs(head, copy)
        return copy
    }
}