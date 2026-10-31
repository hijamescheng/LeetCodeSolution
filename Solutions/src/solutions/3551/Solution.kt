package solutions.`3551`

class Solution {
    /**
     * A variation of the minimum swap to make array/list sorted problem
     * the high-level logic to solve this problem is the same as #Solutions.2471
     */
    fun minSwaps(nums: IntArray): Int {
        val sorted = Array<Pair<Int, Int>>(nums.size) { -1 to -1 }
        for (i in 0 until nums.size) {
            sorted[i] = nums[i] to digitSum(nums[i])
        }

        sorted.sortWith(compareBy<Pair<Int, Int>> { it.second }
            .thenBy { it.first })

        // value -> position
        val curPos = mutableMapOf<Int, Int>()
        for (i in 0 until nums.size) {
            curPos[nums[i]] = i
        }

        var minSwaps = 0
        for (i in 0 until nums.size) {
            val curVal = nums[i]
            val targetVal = sorted[i].first

            if (curVal != targetVal) {
                val targetPos = curPos[targetVal]!!
                nums[i] = targetVal
                nums[targetPos] = curVal

                curPos[targetVal] = i
                curPos[curVal] = targetPos

                minSwaps ++
            }
        }

        return minSwaps
    }

    fun digitSum(value: Int): Int {
        var number = value
        var sum = 0
        while (number > 0) {
            sum += number % 10
            number /= 10
        }

        return sum
    }
}