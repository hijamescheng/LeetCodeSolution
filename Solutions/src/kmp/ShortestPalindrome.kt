package kmp

class ShortestPalindrome {
    // This algorithm uses KMP to find the longest palindromic prefix
    fun shortestPalindrome(s: String): String {
        if (s == "") return s

        val newStr = s + "#" + s.reversed()
        var i = 1
        val dp = IntArray(newStr.length)
        var len = 0
        while (i < newStr.length) {
            if (newStr[i] == newStr[len]) {
                dp[i] = ++ len
                i ++
            } else {
                if (len != 0) {
                    len = dp[len - 1]
                } else {
                    dp[i] = 0
                    i++
                }
            }
        }

        return s.substring(dp.last()).reversed() + s
    }
}