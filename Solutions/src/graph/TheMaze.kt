package graph

class TheMaze {
    /**
     * Solution for leetcode #490 The Maze
     * This solution uses depth first search to explore a path to destination, however, you can only walk on one direction
     * until you hit a wall.
     * Time complexity O(row * col)
     * Space complexity O(row * col)
     */
    fun hasPath(maze: Array<IntArray>, start: IntArray, destination: IntArray): Boolean {
        val rows = maze.size
        val cols = maze[0].size
        val directions = arrayOf(intArrayOf(1, 0), intArrayOf(-1, 0), intArrayOf(0, 1), intArrayOf(0, -1))

        val visited = Array(rows) { BooleanArray(cols) }

        fun dfs(r: Int, c: Int): Boolean {
            if (r == destination[0] && c == destination[1]) return true
            visited[r][c] = true

            for (direction in directions) {
                var nextR = r
                var nextC = c
                // keep rolling until we about to hit a wall
                while (nextR + direction[0] in 0 until rows &&
                    nextC + direction[1] in 0 until cols &&
                    maze[nextR + direction[0]][nextC + direction[1]] == 0) {
                    nextR += direction[0]
                    nextC += direction[1]
                }

                // about to hit a wall in next move
                if (!visited[nextR][nextC]) {
                    if (dfs(nextR, nextC)) return true
                }
            }

            return false
        }

        return dfs(start[0], start[1])
    }
}