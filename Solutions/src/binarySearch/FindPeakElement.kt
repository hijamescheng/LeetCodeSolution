package binarySearch

class FindPeakElement {
    // Leetcode #Solutions.162
    // simply compare the mid value to the value after it
    // if it is going uphill, then the peak value is on its right
    // otherwise, it is on its left including itself
    fun findPeakElement(nums: IntArray): Int {
        var left = 0
        var right = nums.lastIndex
        while (left < right) {
            val mid = left + (right - left) / 2
            if (nums[mid] > nums[mid + 1]) {
                right = mid
            } else {
                left = mid + 1
            }
        }
        return left
    }
}