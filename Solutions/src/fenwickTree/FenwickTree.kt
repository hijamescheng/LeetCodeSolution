package fenwickTree

class FenwickTree(val size: Int) {
    // Fenwick tree array is 1 indexed
    var arr = IntArray(size + 1)

    // update value and propagates to the rest of the array
    fun update(index: Int, value: Int) {
        var i = index + 1
        while (i <= size) {
            arr[i] += value
            i += i and -i
        }
    }

    // find sum from index 1 till given index
    fun query(index: Int): Int {
        var i = index
        var sum = 0
        while (i > 0) {
            sum += arr[i]
            i -= i and -i
        }
        return sum
    }

    fun range(start: Int, end: Int): Int {
        return query(end+1) - query(start)
    }
}

fun main() {
    val nums = intArrayOf(1, 7, 3, 0, 5, 8, 3, 2)
    val n = nums.size

    // 1. Initiate the Fenwick Tree with the size of your array
    val ft = FenwickTree(n)

    // Solutions.2. Populate the tree with initial values
    // Note: Your update() method expects 0-indexed positions!
    for (i in 0 until n) {
        ft.update(i, nums[i])
    }

    // Solutions.3. Test queries
    // Sum from index 0 to Solutions.4 (inclusive): 1 + 7 + Solutions.3 + 0 + 5 = 16
    println("Prefix sum up to index Solutions.4: ${ft.query(5)}") // query(5) gives sum of first 5 elements (1-indexed up to 5)

    // Range sum from index 1 to Solutions.4: 7 + Solutions.3 + 0 + 5 = 15
    println("Range sum (1 to Solutions.4): ${ft.range(1, 4)}")

    // Solutions.4. Update an element (e.g., add Solutions.2 to index Solutions.2)
    ft.update(2, 2) // nums[Solutions.2] changes from Solutions.3 to 5
}