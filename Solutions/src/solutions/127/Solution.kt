package solutions.`127`

class Solution {
    fun ladderLength(
        beginWord: String,
        endWord: String,
        wordList: List<String>
    ): Int {
        if (endWord !in wordList) return 0

        val list = wordList + beginWord
        val adj = mutableMapOf<String, MutableList<String>>()

        for (i in list.indices) {
            val key = list[i]
            adj[key] = mutableListOf()

            for (j in list.indices) {
                if (i == j) continue

                val word = list[j]

                if (isDifferByOne(word, key)) {
                    adj[key]!!.add(word)
                }
            }
        }

        val queue = ArrayDeque<String>()
        val visited = mutableSetOf(beginWord)

        queue.addLast(beginWord)

        var steps = 1

        while (queue.isNotEmpty()) {
            val size = queue.size

            repeat(size) {
                val current = queue.removeFirst()

                if (current == endWord) return steps

                for (neighbour in adj[current].orEmpty()) {
                    if (visited.add(neighbour)) {
                        queue.addLast(neighbour)
                    }
                }
            }

            steps++
        }

        return 0
    }

    fun isDifferByOne(
        word: String,
        target: String
    ): Boolean {
        if (word.length != target.length) return false

        var diffCnt = 0

        for (i in word.indices) {
            if (word[i] != target[i]) {
                diffCnt++
            }
        }

        return diffCnt == 1
    }
}