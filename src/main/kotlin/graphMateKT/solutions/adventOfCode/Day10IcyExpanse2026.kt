package graphMateKT.solutions.adventOfCode

import fastInputReader.InputReader
import graphMateKT.debug
import graphMateKT.graphClasses.Graph
import graphMateKT.graphClasses.Grid
import graphMateKT.graphClasses.IntGraph
import java.io.InputStream
import kotlin.time.measureTime

internal fun main() {
    //val ans = Day10IcyExpanse2026(System.`in`)
    val ans = Day10IcyExpanse2026Part2(System.`in`)
    println(ans)
    System.out.flush()
}

/** Solves https://open.kattis.com/problems/Day10IcyExpanse2026 */
internal fun Day10IcyExpanse2026(inputStream: InputStream): Long {
    val grids = parseGrids(inputStream)
    var ans = 1L
    grids.forEach { grid ->
        val startNodes = grid.nodes().filter { it.data == '@' }
        val regionSum = startNodes.sumOf { start ->
            grid.bfs(start)
            val target = grid.currentVisitedNodes().first { it.data == 'S' }
            val distance = grid.distanceTo(target).toLong()
            distance
        }
        ans *= regionSum
    }
    return ans
}

private fun parseGrids(inputStream: InputStream): MutableList<Grid> {
    val scanner = InputReader(inputStream)
    val input = generateSequence { scanner.nextLine() }.toList().map { it.replace("\r", "") }
    val grids = mutableListOf<Grid>()
    var c = 0
    while (c < input.size) {
        val lines = mutableListOf<String>()
        while (true) {
            val line = input[c++]
            if (line.isEmpty())
                break
            if (c == input.size) {
                break
            }
            lines.add(line)
        }
        val grid = Grid(lines)
        grid.deleteNodesWithData('#')
        grid.connectGridDefault()
        grids.add(grid)
    }
    return grids
}

val dxdy = listOf(0 to -1, -1 to 0, 1 to 0, 0 to 1)

internal fun Day10IcyExpanse2026Part2(inputStream: InputStream): Long {
    val grids = parseGrids(inputStream)
    val neededInstructions = mutableListOf<Long>()
    grids.forEachIndexed { i, grid ->
        debug("Processing grid ${i + 1} of ${grids.size}")
        /*val components = grid.stronglyConnectedComponents()
        val componentSizes = components.map { it.size }
        println(componentSizes)*/
        val graph = Graph()
        graph.connectWithRule { grid ->
            grid as Grid
            dxdy.map { (dx, dy) ->
                moveRobots(grid, dx, dy)
            }
        }
        val robots = grid.nodes().filter { it.data == '@' }
        val targets = grid.nodes().filter { it.data == 'S' }
        val startGrid = grid.copy()
        val targetGrid = startGrid.copy().apply {
            robots.forEach { addNode(it.copy(data = '.')) }
            targets.forEach { addNode(it.copy(data = '@')) }
        }
        graph.addNode(startGrid)
        graph.addNode(targetGrid)
        measureTime {
            graph.bfs(startGrid, targetGrid)
        }.also { debug("Prosessing of grid $i took ${it.inWholeSeconds} seconds") }
        neededInstructions.add(graph.distanceTo(targetGrid).toLong())
    }
    return neededInstructions.reduce { acc, n -> acc * n } // acc = running result, n = next element
}

private fun moveRobots(grid: Grid, dx: Int, dy: Int): Grid {
    val nextGrid = grid.copy()
    grid.nodes().forEach { t ->
        if (t.data == '@') {
            grid.xy2NodeOrNull(t.x + dx, t.y + dy)?.let { nextNode ->
                nextGrid.addNode(nextNode.copy(data = '@'))
                nextGrid.addNode(t.copy(data = '.'))
            }
        }
    }
    return nextGrid
}