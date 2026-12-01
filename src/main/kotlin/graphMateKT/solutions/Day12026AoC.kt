package graphMateKT.solutions

import fastInputReader.InputReader
import java.io.InputStream

internal fun main() {
    val ans = Day12026AoC(System.`in`)
    println(ans)
    System.out.flush()
}

/** Solves https://open.kattis.com/problems/Day12026AoC */
internal fun Day12026AoC(inputStream: InputStream): Int {
    val scanner = InputReader(inputStream)
    val input = generateSequence { scanner.nextString() }.toList().map { it.toInt() }
    val frequency = mutableMapOf<Int,Int>()
    input.forEach { nr ->
        frequency[nr] = frequency.getOrPut(nr, {0}) + 1
    }
    val a = frequency.toList().sortedByDescending { it.second }
    return a[0].first * a[1].first * a[2].first
}

/** Solves https://open.kattis.com/problems/Day12026AoC */
internal fun Day12026AoCPart2(inputStream: InputStream): Int {
    val scanner = InputReader(inputStream)
    val input = generateSequence { scanner.nextString() }.toList().map { it.toInt() }
    val frequency = mutableMapOf<Int,Int>()
    input.forEach { nr ->
        frequency[nr] = frequency.getOrPut(nr, {0}) + 1
    }
    val a = frequency.toList().sortedBy { it.second }
    return a[0].first * a[1].first * a[2].first
}
