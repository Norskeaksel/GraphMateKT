package graphMateKT.solutions.adventOfCode

import fastInputReader.InputReader
import graphMateKT.Tile
import graphMateKT.debug
import graphMateKT.graphClasses.Graph
import graphMateKT.graphClasses.Grid
import java.io.InputStream
import kotlin.collections.get
import kotlin.system.measureTimeMillis

internal fun main() {
    // val ans = Day9PeacefulParlor2026(System.`in`)
    val ans = Day9PeacefulParlor2026Part2(System.`in`)
    println(ans)
    System.out.flush()
}

val pipeTime = mapOf('|' to 2, '-' to 3, 'F' to 5, '7' to 7, 'L' to 11, 'J' to 13)

/** Solves https://open.kattis.com/problems/Day9PeacefulParlor2026 */
internal fun Day9PeacefulParlor2026(inputStream: InputStream): String {
    val scanner = InputReader(inputStream)
    val input = generateSequence { scanner.nextString() }.toList()
    val g = Grid(input)
    fillGrid(g)
    return calculateTime(g)
}


private fun fillGrid(g: Grid) {
    g.deleteNodesWithData('#')
    while (true) {
        // g.print()
        g.connectWithRule { t ->
            pipeNeighbours(g, t)
        }
        val spotsWith2Neighbours = g.nodes()
            .filter { t -> t.data == '.' && (g.neighbours(t).run { size == 2 || count { it.data != '.' } == 2 }) }
        if (spotsWith2Neighbours.isEmpty())
            break
        spotsWith2Neighbours.forEach { u ->
            val pipe = neededPipe(g, u)
            g.addNode(u.copy(data = pipe))
        }
    }
}

private fun calculateTime(g: Grid): String {
    var ans = 0L
    g.nodes().forEach { t ->
        ans += (pipeTime[t.data] ?: 0) * (1 + t.x * 1000 + t.y)
    }
    return ans.toString()
}

private fun pipeNeighbours(g: Grid, t: Tile) = when (t.data) {
    '|' -> listOfNotNull(northNode(g, t), southNode(g, t))
    '-' -> listOfNotNull(eastNode(g, t), westNode(g, t))
    'L' -> listOfNotNull(northNode(g, t), eastNode(g, t))
    'J' -> listOfNotNull(northNode(g, t), westNode(g, t))
    '7' -> listOfNotNull(southNode(g, t), westNode(g, t))
    'F' -> listOfNotNull(eastNode(g, t), southNode(g, t))
    '.' -> listOfNotNull(northNode(g, t), eastNode(g, t), westNode(g, t), southNode(g, t))

    else -> error("Invalid tile data: ${t.data}")
}

fun northNode(g: Grid, t: Tile): Tile? {
    val node = g.xy2NodeOrNull(t.x, t.y - 1) ?: return null
    return if (node.data in listOf('|', '7', 'F', '.')) node else null
}

fun westNode(g: Grid, t: Tile): Tile? {
    val node = g.xy2NodeOrNull(t.x - 1, t.y) ?: return null
    return if (node.data in listOf('-', 'L', 'F', '.')) node else null
}

fun southNode(g: Grid, t: Tile): Tile? {
    val node = g.xy2NodeOrNull(t.x, t.y + 1) ?: return null
    return if (node.data in listOf('|', 'L', 'J', '.')) node else null
}

fun eastNode(g: Grid, t: Tile): Tile? {
    val node = g.xy2NodeOrNull(t.x + 1, t.y) ?: return null
    return if (node.data in listOf('-', '7', 'J', '.')) node else null
}

private fun neededPipe(g: Grid, u: Tile): Char {
    val vs = g.neighbours(u).sortedBy { it.data == '.' }.take(2).sortedWith(compareBy(Tile::y, Tile::x))
    val upLeft = vs[0].y < u.y && vs[1].x < u.x
    val upRight = vs[0].y < u.y && vs[1].x > u.x
    val upDown = vs[0].y < u.y && vs[1].y > u.y
    val leftRight = vs[0].x < u.x && vs[1].x > u.x
    val leftDown = vs[0].x < u.x && vs[1].y > u.y
    val rightDown = vs[0].x > u.x && vs[1].y > u.y
    val pipe = when {
        upLeft -> 'J'
        upRight -> 'L'
        upDown -> '|'
        leftRight -> '-'
        leftDown -> '7'
        rightDown -> 'F'
        else -> error("Invalid neighbour configuration for tile at (${u.x}, ${u.y})")
    }
    return pipe
}

internal fun Day9PeacefulParlor2026Part2(inputStream: InputStream): String {
    val scanner = InputReader(inputStream)
    val input = generateSequence { scanner.nextString() }.toList()
    val g = Grid(input)
    fillGrid(g)
    val graph = Graph()
    graph.addNode(g)
    graph.connectWithRule { grid ->
        nextStates(grid as Grid)
    }
    measureTimeMillis {
        debug("Starting DFS")
        graph.dfs(g)
    }.also { time ->
        debug("DFS took $time ms")
    }

    val finalGrid = graph.visitedNodes().first { (it as Grid).nodes().none { it.data == '.' } } as Grid
    /* debug("finalGrid")
    finalGrid.print()*/
    return calculateTime(finalGrid)
}

val upPipes = setOf('|', '7', 'F')
val ups = upPipes + setOf('.')
val downPipes = setOf('|', 'L', 'J')
val downs = downPipes + setOf('.')
val leftPipes = setOf('-', 'L', 'F')
val lefts = leftPipes + setOf('.')
val rightPipes = setOf('-', 'J', '7')
val rights = rightPipes + setOf('.')

private fun nextStates(g: Grid): List<Grid> {
    /*g.print()
    System.err.println()
    */
    val nextPipeSpot = g.nodes().filter { it.data == '.' }.minByOrNull { u ->
        g.getStraightNeighbours(u).count { v -> u in g.neighbours(v) }
    } ?: return emptyList()
    with(nextPipeSpot) {
        val up = g.xy2NodeOrNull(x, y - 1)
        val left = g.xy2NodeOrNull(x - 1, y)
        val right = g.xy2NodeOrNull(x + 1, y)
        val down = g.xy2NodeOrNull(x, y + 1)
        val potentialPipes = findPotentialPipes(up, down, left, right)
        return potentialPipes.mapNotNull { type ->
            val gCopy = g.copy()
            gCopy.addNode(nextPipeSpot.copy(data = type))
            fillGrid(gCopy)
            /*debug("gCopy")
            gCopy.print()
            System.err.println()*/
            val componets = gCopy.stronglyConnectedComponents()
            val makesSmallClosedLoop = componets.size > 1 && componets.any { c -> c.all { it.data != '.' } }
            if (makesSmallClosedLoop) null else gCopy
        }
    }
}

private fun findPotentialPipes(
    up: Tile?,
    down: Tile?,
    left: Tile?,
    right: Tile?
): List<Char> = listOf('|', '-', 'J', 'L', '7', 'F').filter { p ->
    val works = when (p) {
        '|' -> up?.data in ups && down?.data in downs && left?.data !in leftPipes && right?.data !in rightPipes
        '-' -> left?.data in lefts && right?.data in rights && up?.data !in upPipes && down?.data !in downPipes
        'J' -> up?.data in ups && left?.data in lefts && right?.data !in rightPipes && down?.data !in downPipes
        'L' -> up?.data in ups && right?.data in rights && left?.data !in leftPipes && down?.data !in downPipes
        '7' -> left?.data in lefts && down?.data in downs && up?.data !in upPipes && right?.data !in rightPipes
        'F' -> down?.data in downs && right?.data in rights && up?.data !in upPipes && left?.data !in leftPipes
        else -> error("Nah")
    }
    works
}

private fun Grid.copy() = this.let { g ->
    Grid(width, height, false).apply {
        g.nodes().forEach { addNode(it) }
    }
}