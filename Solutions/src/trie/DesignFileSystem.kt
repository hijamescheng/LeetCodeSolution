package trie

/**
 * Code solution for leetcode #1166
 * This problem is designed to be solved with a Trie data structure.
 * all the parent folder checking are essentially prefix checking with Trie
 */
class DesignFileSystem {
    val trie = Trie()

    fun createPath(path: String, value: Int): Boolean {
        return trie.insert(path, value)
    }

    fun get(path: String): Int {
        return trie.search(path)
    }

    class Trie {
        val root = TrieNode()

        data class TrieNode(
            val value: Int = -1,
            val children: MutableMap<String, TrieNode> = mutableMapOf<String, TrieNode>(),
            val isEnd: Boolean = false
        )

        // return ture if path can be added or false if path already exists
        fun insert(path: String, newValue: Int): Boolean {
            val pathArr = path.substring(1).split("/")
            var node = root
            var i = 0
            while (i < pathArr.size - 1) {
                if (node.children.contains(pathArr[i])) {
                    node = node.children[pathArr[i]]!!
                } else {
                    return false
                }
                i++
            }
            // file already exists return false
            if (node.children.contains(pathArr[i])) return false

            node.children[pathArr[i]] = TrieNode(
                value = newValue,
                isEnd = true
            )
            return true
        }

        fun search(path: String): Int {
            var current = root
            val pathArr = path.substring(1).split("/")
            for (file in pathArr) {
                if (current.children.contains(file)) {
                    current = current.children[file]!!
                } else {
                    return -1
                }
            }

            return current.value
        }
    }
}