package util

import java.util.PriorityQueue
import kotlin.math.min

fun main() {

}

fun findCheapestPrice(n: Int, flights: Array<IntArray>, src: Int, dst: Int, k: Int): Int {
    if (src == dst) return 0
    // create adj from -> [to, price]
    val adj = mutableMapOf<Int, MutableList<IntArray>>()
    for (flight in flights) {
        val from = flight[0]
        val to = flight[1]
        val price = flight[2]
        adj.getOrPut(from) { mutableListOf<IntArray>() }.add(intArrayOf(to, price))
    }

    // cheapest price to reach city n with most k stops
    val distance = Array(n) { IntArray(k + 1) { Int.MAX_VALUE }}
    // to reach city i with price j
    val pq = PriorityQueue<Pair<Int, Int>>(compareBy{it.second})
    pq.offer(0 to 0)

    var stops = 0
    while (pq.isNotEmpty()) {
        val current = pq.poll()
        val neighbours = adj[current.first] ?: emptyList()
        for(neighbour in neighbours) {
            val to = current.first
            val newPrice = current.second + neighbour[1]
            if (stops <= k && distance[to][stops] > newPrice) {
                distance[to][stops] = newPrice
                pq.offer(Pair(to, newPrice))
            }
        }
    }

    var minPrice = Int.MAX_VALUE
    for (price in distance[dst]) {
        minPrice = min(minPrice, price)
    }

    return if (minPrice == Int.MAX_VALUE) -1 else minPrice
}