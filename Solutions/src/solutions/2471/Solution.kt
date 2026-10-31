package solutions.`2471`

import util.TreeNode
import java.util.LinkedList

class Solution {
    /**
     * The idea is to traverse the binary tree level by level,
     * at each level, we collect all the nodes' value in a list, then this question becomes
     * minimum swaps to make an unsorted list sorted.
     *
     * This algorithms teaches you how to travel a binary tree level by level and collect all the nodes at each level
     * and how to solve minimum swap to make unsorted list sorted problem
     *
     * Time complexity: O(nlogn)
     * Space complexity: O(n)
     */
    fun minimumOperations(root: TreeNode?): Int {
        if (root == null) return 0
        val queue = LinkedList<TreeNode>()
        queue.addLast(root)
        var totalSwaps = 0

        // BFS traversal of binary tree and collect nodes' values in a list for each level
        while (queue.isNotEmpty()) {
            val levelSize = queue.size
            val levelList = mutableListOf<Int>()

            repeat(levelSize) {
                val current = queue.removeFirst()
                levelList.add(current.`val`)
                if (current.left != null) queue.addLast(current.left!!)
                if (current.right != null) queue.addLast(current.right!!)
            }

            // calculate minimum swaps to sort values of current level
            totalSwaps += getMinimumSwapsToSorted(levelList)
        }

        return totalSwaps
    }

    /**
     * Standard solution to solve minimum swaps to make unsorted list of distinct numbers sorted.
     * - first make a sorted copy of the original list
     * - we keep track of the current positions of each value in the original unsorted list
     * - iterate values one by one and compares it to the sorted value, if the current value is not in supposed position
     * - we swap it with the value in the sorted list at the same position.
     */
    fun getMinimumSwapsToSorted(unSortedList: MutableList<Int>): Int {
        val sorted = unSortedList.toList().sorted()
        val currentPos = mutableMapOf<Int, Int>()
        for (i in 0 until unSortedList.size) {
            currentPos[unSortedList[i]] = i
        }
        var numOfSwaps = 0

        for (i in 0 until unSortedList.size) {
            if (unSortedList[i] != sorted[i]) {
                numOfSwaps ++

                val currVal = unSortedList[i]
                val targetVal = sorted[i]
                val targetPos = currentPos[targetVal]!!

                unSortedList[i] = targetVal
                unSortedList[targetPos] = currVal

                currentPos[targetVal] = i
                currentPos[currVal] = targetPos
            }
        }
        return numOfSwaps
    }
}