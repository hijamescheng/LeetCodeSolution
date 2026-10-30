package binarySearch

class FindMinimumInRotatedSortedArray {
    // Leetcode 153
    fun findMin(nums: IntArray): Int {
        if (nums.size == 1) return nums[0]
        var l = 0
        var r = nums.size - 1
        if (nums[r] > nums[l]) return nums[0]

        while (l <= r) {
            val mid = l + (r - l) / 2
            if (nums[mid] > nums[mid+1]) return nums[mid+1]
            if (nums[mid - 1] > nums[mid]) return nums[mid]
            if (nums[mid] > nums[0]) {
                l = mid + 1
            } else {
                r = mid - 1
            }
        }

        return -1
    }
}