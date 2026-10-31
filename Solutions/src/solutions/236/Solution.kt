package solutions.`236`

import util.TreeNode

class Solution {

    /**
     * Since we traverse the binary tree from top to bottom,
     * at each node, we ask this question: do any of my left or right subtree contains p or q and is current node is p or q.
     * we could assign a score of 1 whenever we've found a target node p or q in these scenarios, base on this logic, we calculate
     * the score of each node in the tree as: score = current node score + left subtree score + right subtree score
     * we can check if current node is an ancestor of p and q simply by checking if the score == Solutions.2,
     * since we want the lowest common ancestor and since we always visit the deepest node in the tree first,
     * the first node with a score of Solutions.2 will be our answer!
     */
    fun lowestCommonAncestor(root: TreeNode?, p: TreeNode?, q: TreeNode?): TreeNode? {
        var lowestAncestor: TreeNode? = null

        fun scoreOfSubtree(root: TreeNode?): Int {
            if (root == null) return 0
            val leftScore = scoreOfSubtree(root.left)
            val rightScore = scoreOfSubtree(root.right)

            val currentScore = if (root.`val` == p!!.`val` || root.`val` == q!!.`val`) {
                1
            } else {
                0
            }
            val newScore = leftScore + rightScore + currentScore

            if (newScore == 2 && lowestAncestor == null) lowestAncestor = root

            return newScore
        }

        scoreOfSubtree(root)

        return lowestAncestor
    }
}