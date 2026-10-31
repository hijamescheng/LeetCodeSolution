package solutions.`3942`

class Solution {

    fun minOperations(nums: IntArray): Int {
        val n = nums.size
        val zero = nums.indexOf(0)

        var increasing = true
        var decreasing = true

        for (i in 0 until n) {
            // Walk right from zero
            if (nums[(zero + i) % n] != i) {
                increasing = false
            }

            // Walk left from zero
            if (nums[(zero - i + n) % n] != i) {
                decreasing = false
            }
        }

        var ans = Int.MAX_VALUE

        if (increasing) {
            // Rotate left
            ans = minOf(ans, zero)

            // Reverse, rotate, reverse
            ans = minOf(ans, n - zero + 2)
        }

        if (decreasing) {
            // Rotate left, then reverse
            ans = minOf(ans, (zero + 1) % n + 1)

            // Reverse, then rotate left
            ans = minOf(ans, n - zero)
        }

        return if (ans == Int.MAX_VALUE) -1 else ans
    }

}