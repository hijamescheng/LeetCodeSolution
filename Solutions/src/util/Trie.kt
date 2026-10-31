package util

import java.time.chrono.IsoEra

/**
 * Initiate a Trie time complexity O(S) where S equals to the total length
 * of all words inserted to the Trie
 */
class Trie {

    private class TrieNode {
        val children = arrayOfNulls<TrieNode>(26)
        var isEndOfWord = false
    }

    private val root = TrieNode()

    // Insert a word time complexity O(L)
    fun insert(word: String) {
        var node = root

        for (char in word) {
            val index = char - 'a'

            if (node.children[index] == null) {
                node.children[index] = TrieNode()
            }
            node = node.children[index]!!
        }

        node.isEndOfWord = true
    }

    // Search a word time complexity O(L)
    fun search(word: String): Boolean {
        var node = root

        for (char in word) {
            val index = char - 'a'
            node = node.children[index] ?: return false
        }

        return node.isEndOfWord
    }

    // Time complexity O(L)
    fun startsWith(prefix: String): Boolean {
        var node = root

        for (char in prefix) {
            val index = char - 'a'

            node = node.children[index] ?: return false
        }

        return true
    }
}

fun main() {
    val trie = Trie()
    // initiate trie
    trie.insert("test")
    trie.insert("apple")
    trie.insert("orange")
    println(trie.search("test"))
    println(trie.search("orangeee"))
    println(trie.startsWith("ora"))
}