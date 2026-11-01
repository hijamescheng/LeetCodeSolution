package solutions.`307`

import fenwickTree.FenwickTree

class NumArray(val nums: IntArray) {
    var bit: FenwickTree = FenwickTree(nums.size)
    var arr: IntArray = nums

    init {
        for (i in nums.indices) {
            bit.update(i, nums[i])
        }
    }

    fun update(index: Int, `val`: Int) {
        val diff = `val` - arr[index]
        arr[index] = `val`
        bit.update(index, diff)
    }

    fun sumRange(left: Int, right: Int): Int {
        return bit.range(left, right)
    }
}