package org.example

/**
 * Code for Chaining + modular hashing. It rehashes when the load is greater than 0.75.
 */

class HashAssociativeArray<K : Any, V>(
    initialCapacity: Int = 11
) : AssociativeArray<K, V> {

    private data class Entry<K, V>(val key: K, var value: V)

    private var capacity: Int = nextPrime(maxOf(3, initialCapacity))
    private var buckets: Array<MutableList<Entry<K, V>>> = Array(capacity) { mutableListOf() }
    private var count: Int = 0
    private val loadFactorThreshold = 0.75

    override fun set(k: K, v: V) {
        val idx = indexFor(k)
        val bucket = buckets[idx]
        for (e in bucket) {
            if (e.key == k) { e.value = v; return } // why: update should not change size
        }
        bucket.add(Entry(k, v))
        count++
        if (count.toDouble() / capacity > loadFactorThreshold) {
            rehash(nextPrime(capacity * 2))
        }
    }

    override fun contains(k: K): Boolean {
        val bucket = buckets[indexFor(k)]
        for (e in bucket) if (e.key == k) return true
        return false
    }

    override fun get(k: K): V? {
        val bucket = buckets[indexFor(k)]
        for (e in bucket) if (e.key == k) return e.value
        return null
    }

    override fun remove(k: K): Boolean {
        val bucket = buckets[indexFor(k)]
        val it = bucket.listIterator()
        while (it.hasNext()) {
            val e = it.next()
            if (e.key == k) {
                it.remove()
                count--
                return true
            }
        }
        return false
    }

    override fun size(): Int = count

    override fun keyValuePairs(): List<Pair<K, V>> {
        val out = ArrayList<Pair<K, V>>(count)
        for (b in buckets) for (e in b) out.add(e.key to e.value)
        return out
    }

    private fun indexFor(k: K): Int = (k.hashCode() and 0x7fffffff) % capacity

    private fun rehash(newCapacity: Int) {
        val old = buckets
        capacity = newCapacity
        buckets = Array(capacity) { mutableListOf() }
        for (b in old) for (e in b) {
            // direct reinsertion; count unchanged
            buckets[indexFor(e.key)].add(Entry(e.key, e.value))
        }
    }

    private fun isPrime(n: Int): Boolean {
        if (n < 2) return false
        if (n % 2 == 0) return n == 2
        var i = 3
        while (i * i <= n) {
            if (n % i == 0) return false
            i += 2
        }
        return true
    }
    private fun nextPrime(n0: Int): Int {
        var n = if (n0 <= 2) 2 else n0
        if (n % 2 == 0) n++
        while (!isPrime(n)) n += 2
        return n
    }
}