package solutions.`3732`

import kotlin.math.abs

class Solution {
    fun maxProduct(nums: IntArray): Long {
        var max = 0L
        var max2 = 0L
        for (n in nums) {
            val v = abs(n.toLong())
            if (v > max) {
                max2 = max
                max = v
            } else if (v > max2) {
                max2 = v
            }
        }

        return max * max2 * 1_000_00L
    }
}