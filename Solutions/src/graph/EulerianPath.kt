package graph

import java.util.LinkedList
import java.util.PriorityQueue

class EulerianPath {

    fun findItinerary(tickets: List<List<String>>): List<String> {
        val adj = mutableMapOf<String, PriorityQueue<String>>()
        for (i in 0 until tickets.size) {
            adj.getOrPut(tickets[i][0]) { PriorityQueue<String>() }.add(tickets[i][1])
        }

        val result = LinkedList<String>()

        fun dfs(city: String) {
            val destination = adj[city]
            while (destination != null && destination.isNotEmpty()) {
                dfs(destination.poll())
            }
            result.addFirst(city)
        }
        dfs("JFK")

        return result
    }
}