package util

import java.util.PriorityQueue

class UnionFind(n: Int) {
    private val parents = IntArray(n) { it }
    private val size = IntArray(n) { 1 }

    var components = n
        private set

    // Find parent node of x
    fun find(x: Int): Int {
        if (parents[x] != x) {
            parents[x] = find(parents[x])
        }
        return parents[x]
    }

    // connect two components
    fun union(x: Int, y: Int): Boolean {
        val parentX = find(x)
        val parentY = find(y)
        if (parentX == parentY) return false
        if (size[parentY] < size[parentX]) {
            parents[parentY] = parentX
            size[parentX] += size[parentY]
        } else {
            parents[parentX] = parentY
            size[parentY] += size[parentX]
        }
        components --
        return true
    }

    fun connected(x: Int, y: Int): Boolean {
        return find(x) == find(y)
    }

    fun componentSize(x: Int): Int {
        return size[find(x)]
    }
}

fun minCostConnectPoints(points: Array<IntArray>): Int {
    // u, v, cost
    val edges = PriorityQueue<IntArray>(compareBy { it[2] })
    fun getCost(i: Int, j: Int): Int {
        return abs(points[i][0] - points[j][0]) + abs(points[i][1] - points[j][1])
    }

    for (i in 0 until points.size) {
        for (j in i+1 until points.size) {
            edges.offer(intArrayOf(i, j, getCost(i, j)))
        }
    }

    var numberEdgesConnected = 0
    val unionFind = UnionFind(points.size)
    var minimumCost = 0

    while (pq.isNotEmpty()) {
        val currentEdge = pq.poll()
        if (unionFind.connect(currentEdge[0], currentEdge[1])) {
            minimumCost += currentEdge[2]
            numberEdgesConnected ++
        }
        if (numberEdgesConnected == points.size - 1) return minimumCost
    }

    return -1
}

class UnionFind1(n: Int) {

    val parent = IntArray(n)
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