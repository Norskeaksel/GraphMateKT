package graphMateKT.solutions.adventOfCode

import fastInputReader.InputReader
import graphMateKT.graphClasses.Graph
import java.io.InputStream

internal fun main() {
    val ans = Day2FulminatingFarmland2026(System.`in`)
    //val ans = Day2FulminatingFarmland2026Part2(System.`in`)
    println(ans)
    System.out.flush()
}

/** Solves https://open.kattis.com/problems/Day2FulminatingFarmland2026 */
internal fun Day2FulminatingFarmland2026(inputStream: InputStream): String {
    val scanner = InputReader(inputStream)
    val program = scanner.nextLine()!!
    return run_program(program)
}

internal fun Day2FulminatingFarmland2026Part2(inputStream: InputStream): String {
    val scanner = InputReader(inputStream)
    val input = scanner.nextLine()!!
    val order = "rvbgyo"
    val program = input.toList().sortedBy { order.indexOf(it) }.joinToString("")
    return run_program(program)
}


private fun run_program(program: String): String {
    val graph = Graph()
    graph.addEdge('r', 'o')
    graph.addEdge('o', 'y')
    graph.addEdge('y', 'g')
    graph.addEdge('g', 'b')
    graph.addEdge('b', 'v')
    graph.addEdge('v', 'r')
    // graph.visualizeGraph()
    var u = 'r'
    var ans = 0.0
    program.forEach { v ->
        graph.bfs(u, v)
        ans += graph.distanceTo(v)
        u = v
    }
    return ans.toInt().toString()
}
