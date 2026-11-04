package solutions.`443`

class Solution {
    // Tow pointer solution
    fun compress(chars: CharArray): Int {
        var write = 0 // Pointer for where to write in the array
        var read = 0  // Pointer for scanning the array

        while (read < chars.size) {
            val currentChar = chars[read]
            var count = 0

            // Count consecutive occurrences of the current character
            while (read < chars.size && chars[read] == currentChar) {
                read++
                count++
            }

            // 1. Write the character itself
            chars[write++] = currentChar

            // 2. If count is greater than 1, write the digits of the count
            if (count > 1) {
                for (digit in count.toString()) {
                    chars[write++] = digit
                }
            }
        }
        val list = (0 until 10)

        return write
    }
}