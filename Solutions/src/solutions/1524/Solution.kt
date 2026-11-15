package solutions.`1524`

class Solution {
    fun numOfSubarrays(arr: IntArray): Int {
        val odd = IntArray(arr.size)
        val even = IntArray(arr.size)
        odd[0] = if (arr[0] % 2 == 0) 0 else 1
        even[0] = if (arr[0] % 2 == 0) 1 else 0
        var ans = odd[0]
        val mod = 1_000_000_007
        // odd[i] number of sub array ending at i
        for (i in 1 until arr.size) {
            if (arr[i] % 2 == 0) {
                // even add odd = odd
                odd[i] = odd[i-1] % mod
                even[i] = (even[i-1] + 1) % mod
            } else {
                // odd add + event = odd
                odd[i] = (even[i-1] + 1) % mod
                even[i] = odd[i-1] % mod
            }
            ans = (ans + odd[i]) % mod
        }
        return ans
    }
}