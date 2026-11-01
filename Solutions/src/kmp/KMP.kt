package kmp

class KMP {

    fun stringMatching(str: String, pattern: String): Int {
        if (pattern.isEmpty()) return 0
        val lps = buildLSP(pattern)
        var j = 0

        for (i in 0 until str.length) {
            while (j > 0 && str[i] != pattern[j]) {
                j = lps[j-1]
            }

            if (str[i] == pattern[j]) {
                j ++
            }

            if (j == pattern.length) {
                return i - pattern.length + 1
                // If need to find all occurrences
                // result.add(i - j + 1) - record the start index of an occurrence
                // j = lsp[j - 1] // reset j value to continue look for more occurrences
            }
        }

        return -1
    }

    fun buildLSP(pattern: String): IntArray {
        val lps = IntArray(pattern.length) { 0 }
        var j = 0
        for (i in 1 until pattern.length) {
            while (j > 0 && pattern[j] != pattern[i]) {
                j = lps[j - 1]
            }

            if (pattern[i] == pattern[j]) {
                j++
            }

            lps[i] = j
        }

        return lps
    }
}