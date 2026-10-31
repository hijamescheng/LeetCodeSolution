package solutions.`3355`

class Solution {
    fun isZeroArray(nums: IntArray, queries: Array<IntArray>): Boolean {
        val diffArray = IntArray(nums.size + 1)
        for (query in queries) {
            diffArray[query[0]] += 1
            diffArray[query[1] + 1] -= 1
        }
        for (i in 1 until diffArray.size) {
            diffArray[i] = diffArray[i-1] + diffArray[i]
        }

        for (i in nums.indices) {
            if (diffArray[i] < nums[i]) return false
        }
        return true
    }
}