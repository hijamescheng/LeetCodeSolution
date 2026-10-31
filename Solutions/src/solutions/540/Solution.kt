package solutions.`540`

class Solution {

    // The give array must be of odd size
    // Whenever we find a value in the array, we check if it is equal to its previous or item after it
    // if so, we then check which section have odd length and continue binary search on that section.
    // otherwise, we find our value.
    fun singleNonDuplicate(nums: IntArray): Int {
        var low = 0
        var high = nums.size - 1
        while (low < high) {
            val middle = low + (high - low) / 2
            if (nums[middle] == nums[middle-1]) {
                if ((middle - 1) % 2 == 0) {
                    low = middle + 1
                } else {
                    high = middle - 2
                }
            } else if (nums[middle] == nums[middle+1]) {
                if ((middle) % 2 == 0) {
                    low = middle + 2
                } else {
                    high = middle - 1
                }
            } else {
                return nums[middle]
            }
        }

        return nums[low]
    }
}