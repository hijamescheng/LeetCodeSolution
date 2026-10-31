package solutions.`516`

import kotlin.math.max

class Solution {
    // The key to this solution is to use a two pointer approach starting from both end of the string
    // if s[i] == s[j] we then advance both pointers towards the center of the string to explore further
    // otherwise, we explore the substring i+1 .. j and i .. j-1 to find the palindrome
    fun longestPalindromeSubseq(s: String): Int {
        val memo = Array(s.length) { IntArray(s.length) { -1 }}

        fun dfs(i: Int, j: Int, memo: Array<IntArray>): Int {
            if (i == j) return 1
            if (i > j) return 0
            if (memo[i][j] != -1) return memo[i][j]

            memo[i][j] = if (s[i] == s[j]) {
                dfs(i+1, j-1, memo) + 2
            } else {
                max(dfs(i+1, j, memo), dfs(i, j-1, memo))
            }

            return memo[i][j]
        }

        return dfs(0, s.length - 1, memo)
    }
}