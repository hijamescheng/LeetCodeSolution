package kmp

class ShortestPalindrome {

    // This algorithm uses KMP to find the longest palindromic prefix
    // We first transform the input string into s + "#" + s.reversed()
    // then build a lps array with KMP algorithm, the last value in the lsp array is the length of
    // longest palindromic prefix of the original string.
    fun shortestPalindrome(s: String): String {
        val transformedStr = s + "#" + s.reversed()
        val lps = buildLps(transformedStr)
        val longestPrefix = lps[lps.lastIndex]
        val stringToInsert = s.substring(longestPrefix).reversed()
        return stringToInsert + s
    }

    fun buildLps(s: String) : IntArray {
        val lps = IntArray(s.length)
        var previousLen = 0
        for (i in 1 until s.length) {
            while (previousLen > 0 && s[i] != s[previousLen]) {
                previousLen = lps[previousLen-1]
            }

            if (s[i] == s[previousLen]) {
                previousLen ++
            }

            lps[i] = previousLen
        }

        return lps
    }
}