package `875`

import kotlin.math.max

class Solution {
    fun minEatingSpeed(piles: IntArray, h: Int): Int {
        var max = 0
        for (i in piles) {
            max = max(max, i)
        }

        var left = 1
        var right = max

        while (left < right) {
            val mid = left + (right - left) / 2
            when {
                canFinish(piles, mid) <= h -> {
                    right = mid
                }
                else -> {
                    left = mid + 1
                }
            }
        }

        return right
    }

    fun canFinish(piles: IntArray, k: Int): Int {
        var hours = 0
        for (p in piles) {
            hours += Math.ceil(p.toDouble() / k).toInt()
        }
        return hours
    }
}