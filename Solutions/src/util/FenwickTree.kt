package util

class FenwickTree(val size: Int) {
    var arr = IntArray(size + 1)

    fun update(index: Int, value: Int) {
        var i = index + 1
        while (i <= size) {
            arr[i] += value
            i += i and -i
        }
    }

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