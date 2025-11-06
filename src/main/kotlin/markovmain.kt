package org.example

fun main(args: Array<String>) {
    val query = args.getOrNull(0)
        ?: error("Provide a query word as the first argument (e.g., the)")


    val text = readResource("/pg5000.txt")
        ?: generateSequence(::readLine).toList().joinToString("\n")

    val model = MarkovModel()
    model.train(text)

    val counts = model.followers(query)
    if (counts.isEmpty()) {
        println("No followers for \"$query\""); return
    }
    counts.toList().sortedByDescending { it.second }
        .forEach { (w, c) -> println("$w $c") }
}