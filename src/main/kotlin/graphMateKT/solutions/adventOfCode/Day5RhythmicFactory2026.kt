package graphMateKT.solutions.adventOfCode

import fastInputReader.InputReader
import graphMateKT.graphClasses.Graph
import java.io.InputStream


/** Solves https://open.kattis.com/problems/Day5RhythmicFactory2026 */
internal fun Day5RhythmicFactory2026(inputStream: InputStream, maxDistance: Double = 3.0): String {
    val scanner = InputReader(inputStream)
    val input = scanner.nextLine()!!.split(" ").map { button -> button.filterNot { it in "[]" } }
    val graph = Graph()
    val startNode = 0
    graph.addNode(startNode)
    graph.connectWithRule { node ->
        node as Int
        input.map {
            when {
                it.toIntOrNull() != null -> (node.toString() + it).toInt()
                it[0] == '*' -> node * it[1].toString().toInt()
                it[0] == '/' -> node / it[1].toString().toInt()
                it == "oct" -> node.toString(8).toInt()
                it == "bksp" -> if (node.toString().length == 1) 0 else node.toString().dropLast(1).toInt()
                else -> node.toString().replace(it[0], it[3]).toInt()
            }
        }.filter { it.toString().length < 5 }
    }
    graph.bfs(startNode, maxDistance = maxDistance)
    val visited = graph.visitedNodes()
    return visited.sumOf { it.toString().toLong() }.toString()
}
