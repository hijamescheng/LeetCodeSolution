package solutions.`287`

import java.util.PriorityQueue

class Solution {
    // learn Floyd's Tortoise and Hare algorithm
    fun findDuplicate(nums: IntArray): Int {
        var slow = nums[0]
        var fast = nums[0]
        // step 1. find the collision position with slow and fast pointer
        // because the question guarantees duplicate exists, we won't stuck in an infinite loop
        do {
            slow = nums[slow]
            fast = nums[nums[fast]]
        } while (fast != slow)
        // step Solutions.2. reset slow at the start and move both slow and start pointer at the same speed
        // the position where they collide is the entrance of the loop/repeated number
        slow = nums[0]
        while (slow != fast) {
            slow = nums[slow]
            fast = nums[fast]
        }
        return slow
    }
}

class Solution1 {

    data class Node(val row: Int, val col: Int, val weight: Int)

    fun minimumObstacles(grid: Array<IntArray>): Int {
        val rows = grid.size
        val cols = grid[0].size
        val score = IntArray(rows * cols) { Int.MAX_VALUE }
        score[0] = 0

        val dirs = arrayOf(intArrayOf(1, 0), intArrayOf(-1, 0), intArrayOf(0, 1), intArrayOf(0, -1))
        val pq = PriorityQueue<Node>(compareBy { it.weight })
        pq.offer(Node(0, 0, 0))

        while (pq.isNotEmpty()) {
            val current = pq.poll()
            for (dir in dirs) {
                val i = current.row + dir[0]
                val j = current.col + dir[1]
                if (i !in 0 until rows || j !in 0 until cols) continue
                val index = current.row * cols + current.col
                val neibour = i * cols + j
                val weight = score[index] + grid[i][j]

                if (weight < score[neibour]) {
                    score[neibour] = weight
                    pq.offer(Node(i, j, 1))
                }
            }
        }

        return score[score.lastIndex]
    }
}