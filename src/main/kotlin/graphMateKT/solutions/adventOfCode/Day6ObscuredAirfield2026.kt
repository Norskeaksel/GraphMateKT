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
    val graph = buildGraph(inputStream)
    val midNode = graph.furthestNode()
    return midNode.toString()
}

private fun buildGraph(inputStream: InputStream): Graph {
    val scanner = InputReader(inputStream)
    val input = generateSequence { scanner.nextLine() }.map { it.replace("\r", "") }.toList()
    val graph = Graph()
    input.forEach { line ->
        val (u, vs) = line.split("-")
        vs.split(",").forEach { v ->
            graph.connect(u, v)
        }
    }
    val corners = graph.nodes().filter { graph.neighbours(it).size == 2 }
    graph.bfs(corners)
    return graph
}

/** Solves https://open.kattis.com/problems/Day5ObscuredAirfield2026 */
internal fun Day6ObscuredAirfield2026Part2(inputStream: InputStream): String {
    val graph = buildGraph(inputStream)
    val corners = graph.nodes().filter { graph.neighbours(it).size == 2 }
    val ids = Array(4) { if (it == 0) "7" else "${it + 1}" }
    val dists = corners.map { corner ->
        graph.bfs(corner)
        ids.map { id ->
            graph.distanceTo(id)
        }
    }
    println(dists)
    return ""
}

