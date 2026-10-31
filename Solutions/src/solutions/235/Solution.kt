package solutions.`235`

import util.TreeNode

class Solution {
    /**
     * Because it is a BST, the moment p and q split by current node, we've found
     * lowest common ancestor of p and q
     */
    fun lowestCommonAncestor(root: TreeNode?, p: TreeNode?, q: TreeNode?): TreeNode? {
        if (root == null) return null
        if (root.`val` > p!!.`val` && root.`val` > q!!.`val`) {
            return lowestCommonAncestor(root.left, p, q)
        }
        if (root.`val` < p!!.`val` && root.`val` < q!!.`val`) {
            return lowestCommonAncestor(root.right, p, q)
        }

        return root
    }
}