package org.example
class MarkovModel {
    private val model: MutableMap<String, MutableMap<String, Int>> = mutableMapOf()

    fun train(text: String) {
        val words = tokenize(text)
        if (words.size < 2) return
        for (i in 0 until words.size - 1) {
            val w = words[i]; val n = words[i + 1]
            val bucket = model.getOrPut(w) { mutableMapOf() }
            bucket[n] = (bucket[n] ?: 0) + 1
        }
    }

    fun followers(word: String): Map<String, Int> =
        model[word.lowercase()] ?: emptyMap()

    private fun tokenize(s: String): List<String> =
        s.lowercase().split(Regex("[^a-z0-9']+")).filter { it.isNotBlank() }
}