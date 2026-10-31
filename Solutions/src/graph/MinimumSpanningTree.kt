package graph

import java.util.PriorityQueue
import kotlin.math.abs

/**
 * This is the solution for leetcode 1584,
 * This is the Kruskal's minimum spanning tree algorithm
 * Time complexity O(N^2 log N)
 * Space complexity O(N^2) - due to nested loop to generate all edges
 */
class MinimumSpanningTree {
    class Solution {
        fun minCostConnectPoints(points: Array<IntArray>): Int {

            val edges = PriorityQueue<IntArray>(compareBy { it[2] })
            fun getCost(i: Int, j: Int): Int {
                return abs(points[i][0] - points[j][0]) + abs(points[i][1] - points[j][1])
            }
            // 1. Generate all the edges and their cost/weight, added into a priority queue / min-heap
            for (i in 0 until points.size) {
                for (j in i + 1 until points.size) {
                    edges.offer(intArrayOf(i, j, getCost(i, j)))
                }
            }

            var numberEdgesConnected = 0
            val unionFind = UnionFind(points.size)
            var minimumCost = 0
            // 2. We process the edge with the lowest cost one by one
            // for each edge processing, we connect its nodes with an UnionFind
            // if they are connected, we then increment our connected edge count and total cost
            // Exit if the connected edge count has reached [n-1]
            while (edges.isNotEmpty()) {
                val currentEdge = edges.poll()
                if (unionFind.connect(currentEdge[0], currentEdge[1])) {
                    minimumCost += currentEdge[2]
                    numberEdgesConnected++
                    if (numberEdgesConnected == points.size - 1) return minimumCost
                }
            }

            return minimumCost
        }

        class UnionFind(n: Int) {
            val parent = IntArray(n) { it }
            val size = IntArray(n)

            fun find(x: Int): Int {
                if (parent[x] != x) {
                    parent[x] = find(parent[x])
                }
                return parent[x]
            }

            fun connect(x: Int, y: Int): Boolean {
                val parentOfX = find(x)
                val parentOfY = find(y)
                if (parentOfX == parentOfY) return false
                if (size[parentOfX] <= size[parentOfY]) {
                    parent[parentOfX] = parentOfY
                    size[parentOfY] += size[parentOfX]
                } else {
                    parent[parentOfY] = parentOfX
                    size[parentOfX] += size[parentOfY]
                }
                return true
            }
        }
    }
}