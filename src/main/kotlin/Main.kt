package org.example

fun main() {
    val map = HashAssociativeArray<String, Int>()
    map["a"] = 1
    map["b"] = 2
    println("size=${map.size()} a=${map["a"]} contains(b)=${"b" in map}")
}

