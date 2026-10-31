package solutions.`417`

class Solution {
    /**
     * The trick is to traverse from each ocean back to the grid
     * we collect all the nodes that can be reached from each ocean in two separate sets
     * at the end, we only pick the locations that present in both sets.
     */
    val directions = arrayOf(intArrayOf(1, 0), intArrayOf(-1, 0), intArrayOf(0, 1), intArrayOf(0, -1))
    fun pacificAtlantic(heights: Array<IntArray>): List<List<Int>> {
        val rows = heights.size
        val cols = heights[0].size
        val pSet = mutableSetOf<Pair<Int, Int>>()
        val aSet = mutableSetOf<Pair<Int, Int>>()
        // pacific ocean
        for (i in 0 until cols) {
            dfs(heights, pSet, 0, i, heights[0][i])
        }
        for (i in 0 until rows) {
            dfs(heights, pSet, i, 0, heights[i][0])
        }
        // atlantic ocean
        for (i in 0 until cols) {
            dfs(heights, aSet, rows-1, i, heights[rows-1][i])
        }

        for (i in 0 until rows) {
            dfs(heights, aSet, i, cols-1, heights[i][cols-1])
        }

        val ans = mutableListOf<MutableList<Int>>()
        for (p in pSet) {
            if (p in aSet) {
                ans.add(mutableListOf(p.first, p.second))
            }
        }
        return ans
    }

    fun dfs(heights: Array<IntArray>, list: MutableSet<Pair<Int, Int>>, r: Int, c: Int, prev: Int): MutableSet<Pair<Int, Int>> {
        if (r < 0 || r >= heights.size || c < 0 || c >= heights[0].size || heights[r][c] < prev || list.contains(Pair(r,c))) return list

        list.add(Pair(r,c))

        for (dir in directions) {
            val i = r + dir[0]
            val j = c + dir[1]
            if (i < 0 || i >= heights.size || j < 0 || j >= heights[0].size) continue
            dfs(heights, list, i, j, heights[r][c])
        }

        return list
    }
}