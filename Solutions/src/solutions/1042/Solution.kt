package solutions.`1042`

class Solution {

    // only works if number of color >= max degree of a node
    /**
     * iterate each node one by one
     * for each node collect all its neighbour's color
     * assign the smallest color that is available for the current node
     * repeat...
     */
    fun gardenNoAdj(n: Int, paths: Array<IntArray>): IntArray {
        val adj = Array(n+1) { mutableListOf<Int>() }
        for (path in paths) {
            adj[path[0]].add(path[1])
            adj[path[1]].add(path[0])
        }

        val answer = IntArray(n)

        for (i in 1 .. n) {
            val used = BooleanArray(5)
            for (neighbour in adj[i]) {
                if (answer[neighbour-1] > 0) used[answer[neighbour-1]] = true
            }

            for (j in 1 .. 4) {
                if (!used[j]) {
                    answer[i-1] = j
                }
            }
        }

        return answer
    }
}