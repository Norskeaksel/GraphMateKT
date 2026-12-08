package graphMateKT.solutions.adventOfCode

import fastInputReader.InputReader
import graphMateKT.graphClasses.Graph
import java.io.InputStream

internal fun main() {
    val ans = Day6ObscuredAirfield2026(System.`in`)
    println(ans)
    System.out.flush()
}

/** Solves https://open.kattis.com/problems/Day5ObscuredAirfield2026 */
internal fun Day6ObscuredAirfield2026(inputStream: InputStream): String {
    val scanner = InputReader(inputStream)
    val input = generateSequence { scanner.nextLine() }
    val graph = Graph()
    input.forEach { line ->
        val (u, vs) = line.split("-")
        vs.split(",").forEach { v ->
            graph.connect(u,v)
        }
    }
    return graph.nodes().minBy {
        graph.bfs(it)
        graph.distanceTo(graph.furthestNode())
    }.toString()
}
