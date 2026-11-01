package fenwickTree

class CountSmaller {
    // Learn how to use binary index tree to count number of occurrence of numbers dynamically
    // Leetcode #315
    fun countSmaller(nums: IntArray): List<Int> {
        val sortedUnique = nums.distinct().sorted()
        val rankMap = sortedUnique.withIndex().associate { it.value to it.index + 1 }

        val bit = BIT(sortedUnique.size)
        val result = MutableList(nums.size) { 0 }

        // Traverse from right to left
        for (i in nums.indices.reversed()) {
            val rank = rankMap[nums[i]]!!
            result[i] = bit.query(rank - 1)
            bit.update(rank, 1)
        }
        return result
    }

    class BIT(val size: Int) {
        private val tree = IntArray(size + 1)

        fun update(i: Int, delta: Int) {
            var idx = i + 1 // BIT is 1-indexed
            while (idx <= size) {
                tree[idx] += delta
                idx += idx and -idx
            }
        }

        fun query(i: Int): Int {
            var idx = minOf(i + 1, size)
            var sum = 0
            while (idx > 0) {
                sum += tree[idx]
                idx -= idx and -idx
            }
            return sum
        }
    }
}