package `235`

import util.TreeNode

class Solution {
    /**
     * Since it is a binary search tree, we could take advance its property
     * and recursively search for the lowerest common ancestor till
     * the current node value is in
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