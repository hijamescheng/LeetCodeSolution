package solutions.`366`

class TreeNode(var `val`: Int) {
    var left: TreeNode? = null
    var right: TreeNode? = null
}

class Solution {
    
    // essentially we want to group all the nodes that have the same height together
    fun findLeaves(root: TreeNode?): List<List<Int>> {
        val res = mutableListOf<MutableList<Int>>()

        fun dfs(node: TreeNode?): Int {
            if (node == null) return -1

            // Get the height of left and right subtrees
            val leftHeight = dfs(node.left)
            val rightHeight = dfs(node.right)

            // Current node's height is 1 + max height of its children
            val height = maxOf(leftHeight, rightHeight) + 1

            // If this is the first time we've reached this height, add a new list
            if (res.size <= height) {
                res.add(mutableListOf())
            }

            // Add the current node's value to its corresponding height bucket
            res[height].add(node.`val`)

            return height
        }

        dfs(root)
        return res
    }
}