package solutions.`388`

class Solution {
    /**
     * This solution uses a depth first array to keep track of
     * the longest absolute path of a directory where the depth is the
     * index of the array.
     *
     * We iterate through the input array and
     * - whenever we encounter a file, find its parent directory's length + its own length
     * - whenever we encounter a directory, we update the pathLength
     */
    fun lengthLongestPath(input: String): Int {
        val lines = input.split("\n")
        val pathLength = IntArray(lines.size + 1)
        var maxLength = 0

        for (line in lines) {
            val depth = line.takeWhile { it == '\t' }.length
            val name = line.substring(depth)

            if (name.contains('.')) {
                val length = pathLength[depth] + name.length
                maxLength = maxOf(maxLength, length)
            } else {
                // each directory will finish with a '/' so we + 1
                pathLength[depth + 1] =
                    pathLength[depth] + name.length + 1
            }
        }

        return maxLength
    }
}