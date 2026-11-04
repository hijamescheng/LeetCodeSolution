package graph

class TheMazeII {
    /**
     * Variation of the maze, except this problem asks to find the shortest path to destination
     * In the worst case, each of the M * N cells can be re-evaluated. For each cell, we check 4 directions, and rolling in a direction takes up to O(max(M, N))$ steps.
     *
     * Time complexity: O(M * N * max(M,N))
     * Space complexity: O(M * N)
     */
    fun shortestDistance(maze: Array<IntArray>, start: IntArray, destination: IntArray): Int {
        val rows = maze.size
        val cols = maze[0].size
        val directions = arrayOf(intArrayOf(1, 0), intArrayOf(-1, 0), intArrayOf(0, 1), intArrayOf(0, -1))

        val distance = Array(rows) { IntArray(cols) { Int.MAX_VALUE }}
        distance[start[0]][start[1]] = 0

        fun dfs(r: Int, c: Int) {
            for (direction in directions) {
                var nextR = r
                var nextC = c
                var steps = 0
                // keep rolling until we hit a wall
                while (nextR + direction[0] in 0 until rows &&
                    nextC + direction[1] in 0 until cols &&
                    maze[nextR + direction[0]][nextC + direction[1]] == 0) {
                    nextR += direction[0]
                    nextC += direction[1]
                    steps ++
                }

                // about to hit a wall, we update the distance we've travelled
                if (distance[r][c] + steps < distance[nextR][nextC]) {
                    distance[nextR][nextC] = distance[r][c] + steps
                    // start from this new position with shorter path value
                    dfs(nextR, nextC)
                }
            }
        }

        dfs(start[0], start[1])

        val shortestDistance = distance[destination[0]][destination[1]]
        return if (shortestDistance == Int.MAX_VALUE) -1 else shortestDistance
    }
}