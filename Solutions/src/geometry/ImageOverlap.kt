package geometry

import java.util.PriorityQueue
import kotlin.math.max

class ImageOverlap {

    // The trick is to use vector matching.
    // We collect all the coordinates of 1s for img1 and img2 into two collections k1 and k2
    // for each pair of 1s (r1, c1) and (r2, c2) we calculate its vector value
    // the max count of vector value is the answer
    // Time complexity: O(k1 * k2)
    fun largestOverlap(img1: Array<IntArray>, img2: Array<IntArray>): Int {
        val k1 = mutableListOf<Pair<Int, Int>>()
        val k2 = mutableListOf<Pair<Int, Int>>()
        val n = img1.size
        for (i in 0 until n) {
            for (j in 0 until n) {
                if (img1[i][j] == 1) k1.add(i to j)
                if (img2[i][j] == 1) k2.add(i to j)
            }
        }

        val freqMap = mutableMapOf<Pair<Int, Int>, Int>()
        var maxOverlap = 0
        for (i in 0 until k1.size) {
            for (j in 0 until k2.size) {
                val vector = (k2[j].first - k1[i].first) to (k2[j].second - k1[i].second)
                val freq = freqMap.getOrDefault(vector, 0)
                freqMap[vector] = freq + 1
                maxOverlap = max(maxOverlap, freq + 1)
            }
        }

        return maxOverlap
    }
}