package manacher

class Manacher {
    /**
     * This algorithm uses the Manacher's algorithm to find longest palindromic substring
     */
    class Solution {
        fun longestPalindrome(s: String): String {
            if (s.isEmpty()) return ""

            // Transform "abba" into "^#a#b#b#a#$"
            val t = "^#" + s.toList().joinToString("#") + "#$"

            val p = IntArray(t.length)
            var center = 0
            var right = 0

            var bestCenter = 0
            var bestLength = 0

            for (i in 1 until t.length - 1) {
                val mirror = 2 * center - i

                // Reuse the mirrored palindrome's radius
                if (i < right) {
                    p[i] = minOf(right - i, p[mirror])
                }

                // Expand around the current center
                while (t[i + 1 + p[i]] == t[i - 1 - p[i]]) {
                    p[i]++
                }

                // Update the rightmost palindrome
                if (i + p[i] > right) {
                    center = i
                    right = i + p[i]
                }

                // Track the longest palindrome
                if (p[i] > bestLength) {
                    bestLength = p[i]
                    bestCenter = i
                }
            }

            val start = (bestCenter - bestLength) / 2
            return s.substring(start, start + bestLength)
        }
    }
}