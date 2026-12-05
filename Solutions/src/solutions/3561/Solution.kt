package solutions.`3561`

import java.util.LinkedList

class Solution {
    fun resultingString(s: String): String {
        val stack = LinkedList<Char>()
        for (i in 0 until s.length) {
            if (stack.isNotEmpty() && isConsecutive(stack.peek(), s[i])) {
                stack.pop()
            } else {
                stack.push(s[i])
            }
        }
        return stack.joinToString("").reversed()
    }

    fun isConsecutive(a: Char, b: Char): Boolean {
        val i = a - 'a'
        val j = b - 'a'
        val forwardStep = (j - i + 26) % 26
        return forwardStep == 1 || forwardStep == 25
    }
}