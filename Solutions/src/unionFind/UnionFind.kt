package unionFind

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