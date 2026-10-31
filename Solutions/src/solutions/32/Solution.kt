package solutions.`32`

import kotlin.math.max

class Solution {
    fun longestValidParentheses(s: String): Int {
        var left = 0
        var right = 0
        var ans = 0
        for (i in 0 until s.length) {
            if (s[i] == '(') {
                left ++
            } else {
                right ++
            }

            if (left == right) {
                ans = max(ans, 2*right)
            } else if (right > left) {
                left = 0
                right = 0
            }
        }
        left = 0
        right = 0
        for (i in s.length - 1 downTo 0) {
            if (s[i] == '(') {
                left ++
            } else {
                right ++
            }

            if (left == right) {
                ans = max(ans, 2*left)
            } else if (left > right) {
                left = 0
                right = 0
            }
        }

        return ans
    }
}