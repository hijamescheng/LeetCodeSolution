package solutions.`1123`

import util.TreeNode

class Solution {

    fun lcaDeepestLeaves(root: TreeNode?): TreeNode? {
        return depthAndAncestor(root).second
    }

    /**
     * This function returns the depth and common ancestors of a subtree
     * if left subtree have a deeper depth, then return the left subtree's depth + 1 and its ancestor
     * if right subtree have a deeper depth, then return the right subtree's depth + 1 and its ancestor
     * otherwise, return any of the subtree's depth + 1 and current node as ancestor, since both subtrees have the same depth
     */
    fun depthAndAncestor(root: TreeNode?): Pair<Int, TreeNode?> {
        if (root == null) return Pair(0, null)
        val left = depthAndAncestor(root.left)
        val right = depthAndAncestor(root.right)

        if (left.first > right.first) {
            return Pair(left.first + 1, left.second)
        }
        if (left.first < right.first) {
            return Pair(right.first + 1, right.second)
        }
        return Pair(right.first+1, root)
    }
}