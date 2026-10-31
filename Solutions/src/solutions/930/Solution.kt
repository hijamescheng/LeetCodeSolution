package solutions.`930`

class Solution {
    /**
     * The intuition is to use a balance to count 0 and 1s
     * whenever we encounter a 0 deduct balance value by 1
     * whenever we encounter a 1 increment balance value by 1
     * sub-arrays between two same balance value will have the same number of 0 and 1s
     */
    fun numSubarraysWithSum(A: IntArray, S: Int): Int {
        var sum = 0
        val map = mutableMapOf<Int, Int>()
        map[0] = 1
        var res = 0
        for (i in 0 until A.size) {
            sum += A[i]
            res += map.getOrDefault(sum-S, 0)
            map[sum] = map.getOrDefault(sum, 0) + 1
        }

        return res
    }
}

fun main() {

}