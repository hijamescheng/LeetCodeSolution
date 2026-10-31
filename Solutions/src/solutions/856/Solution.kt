package solutions.`856`

class Solution {
    /**
     * Keep track of the balance of the string, for every ) that immediately followed by (
     * the answer is 1 shl balance i.e Solutions.2^balance as the balance is the number of exterior set of
     * parentheses that wrapped around the core.
     */
    fun scoreOfParentheses(s: String): Int {
        var balance = 0
        var score = 0
        for (i in 0 until s.length) {
            if (s[i] == '(') {
                balance ++
            } else {
                balance --
                if (s[i-1] == '(') score += 1 shl balance
            }
        }

        return score
    }
}