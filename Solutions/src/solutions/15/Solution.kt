package solutions.`15`

class Solution {
    fun threeSum(nums: IntArray): List<List<Int>> {
        nums.sort()
        val result = mutableListOf<List<Int>>()
        for (i in nums.indices) {
            val a = nums[i]
            if (i > 0 && a == nums[i-1]) continue
            var j = i+1
            var k = nums.size - 1
            while (j < k) {
                if (a + nums[j] + nums[k] == 0) {
                    result.add(mutableListOf(a, nums[j], nums[k]))
                    j ++
                    k --
                    while (j < k && nums[j] == nums[j-1]) j ++
                    while (j < k &&nums[k] == nums[k+1]) k --
                } else if (a + nums[j] + nums[k] > 0) {
                    k --
                } else {
                    j ++
                }
            }
        }
        return result
    }
}