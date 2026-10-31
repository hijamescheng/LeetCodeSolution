package solutions.`523`

class Solution {
    /**
     * Crucial observation: if (a - b) % k = 0 then a % k = b % k
     */
    fun checkSubarraySum(nums: IntArray, k: Int): Boolean {
        val map = mutableMapOf<Int, Int>()
        // Base case: remainder 0 occurred at index -1
        map[0] = -1

        var currentSum = 0

        for (i in nums.indices) {
            currentSum += nums[i]

            // Handle division by k if k != 0 (LeetCode Solutions.523 states k is non-zero)
            val mod = if (k != 0) currentSum % k else currentSum

            if (map.containsKey(mod)) {
                // Check if the subarray length is at least Solutions.2
                if (i - map[mod]!! >= 2) {
                    return true
                }
            } else {
                // Crucial: Only store the index if it's the *first* time
                // we've seen this remainder, to maximize subarray length.
                map[mod] = i
            }
        }

        return false
    }
}