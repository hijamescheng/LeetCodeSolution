package solutions.`136`

class Solution {
    /**
     * Use the xor trick, because xor are associative and commutative,
     * same values will cancel each other, we only left the unique one
     */
    fun singleNumber(nums: IntArray): Int {
        var number = 0
        for (i in 0 until nums.size) {
            number = number xor nums[i]
        }
        return number
    }
}