package graph

import java.util.LinkedList

/**
 * Kahn's algorithm (BFS) for topological sorting
 * Time complexity  O(V+E)
 * Space complexity O(V+E)
 */
class TopologicalSort {

    fun canFinish(numCourses: Int, prerequisites: Array<IntArray>): Boolean {
        // preCount[i] -> prerequisites count for course i
        val preCount = IntArray(numCourses)
        // pre -> courses (list of courses depended on it)
        val adj = Array(numCourses) { mutableListOf<Int>() }
        val queue = LinkedList<Int>()

        for (pre in prerequisites) {
            val prerequisite = pre[1]
            val course = pre[0]
            preCount[course] ++
            adj[prerequisite].add(course)
        }

        var numOfCoursesFinished = 0
        for (i in 0 until preCount.size) {
            if (preCount[i] == 0) queue.add(i)
        }

        if (queue.isEmpty()) return false

        while (queue.isNotEmpty()) {
            val current = queue.removeFirst()
            numOfCoursesFinished ++
            adj[current].forEach { neighbour ->
                preCount[neighbour] --
                if (preCount[neighbour] == 0) queue.addLast(neighbour)
            }
        }

        return numOfCoursesFinished == numCourses
    }
}