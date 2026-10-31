package solutions.`325`

import kotlin.math.max

class Solution {
    /**
     * - Due to negative numbers exists in this array, sliding window won't work here.
     * The idea is to use a prefix sum + hashmap, we first build a prefix sum array to help calculate subarray sum
     * since we are looking for two values in the prefix sum such that their difference is k, this is essentially a
     * 2Sum problem, we could use a hash map to record the earliest of each unique sum value and its index we find.
     * Time complexity O(n)
     * Space complexity O(n)
     */
    fun maxSubArrayLen(nums: IntArray, k: Int): Int {
        val prefix = IntArray(nums.size + 1)
        val map = mutableMapOf<Int, Int>()
        for (i in 1 until prefix.size) {
            prefix[i] = prefix[i-1] + nums[i-1]
        }
        var maxLen = 0
        for (i in 0 until prefix.size) {
            val compliment = prefix[i] - k
            if (map.contains(compliment)) {
                maxLen = max(maxLen, i - map[compliment]!!)
            }
            if (!map.contains(prefix[i])) map[prefix[i]] = i
        }

        return maxLen
    }
}