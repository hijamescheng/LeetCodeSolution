package solutions.`721`

class Solution {
    /**
     * Solution for leetcode #721, use DFS to explore all connected emails
     */
    private val adjacent = mutableMapOf<String, MutableList<String>>()
    private val visited = mutableSetOf<String>()
    // recursive DFS travelsal to explore all connected emails and connect them into
    // a list - mergedAccount
    fun dfs(mergedAccount: MutableList<String>, email: String) {
        mergedAccount.add(email)
        visited.add(email)

        val neighbours = adjacent[email] ?: return
        for (neighbour in neighbours) {
            if (neighbour !in visited) {
                dfs(mergedAccount, neighbour)
            }
        }
    }

    fun accountsMerge(accounts: List<List<String>>): List<List<String>> {
        // create adjacency list use the first email as key
        for (account in accounts) {
            val firstEmail = account[1]
            for (i in 2 until account.size) {
                val currentEmail = account[i]
                adjacent.getOrPut(firstEmail) { mutableListOf<String>() }.add(currentEmail)
                adjacent.getOrPut(currentEmail) { mutableListOf<String>() }.add(firstEmail)
            }
        }
        val mergedAccounts = mutableListOf<List<String>>()
        for (account in accounts) {
            val name = account[0]
            val firstEmail = account[1]

            if (firstEmail !in visited) {
                val mergedAccount = mutableListOf<String>()
                mergedAccount.add(name)
                // use dfs to explore all connected nodes, emails
                dfs(mergedAccount, firstEmail)
                // allows to create a reference to the sublist [1 ... n] so we could
                // sort them
                val emailsSubList = mergedAccount.subList(1, mergedAccount.size)
                emailsSubList.sort()
                // add this persons' info back to our final list
                mergedAccounts.add(mergedAccount)
            }
        }

        return mergedAccounts
    }
}