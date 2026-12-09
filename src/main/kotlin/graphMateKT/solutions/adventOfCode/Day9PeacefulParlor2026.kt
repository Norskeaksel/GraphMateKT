package graphMateKT.solutions.adventOfCode

import fastInputReader.InputReader
import graphMateKT.Tile
import graphMateKT.graphClasses.Grid
import java.io.InputStream
import kotlin.collections.get

internal fun main() {
    val ans = Day9PeacefulParlor2026(System.`in`)
    println(ans)
    System.out.flush()
}

var g = Grid(0, 0)
val pipeTime = mapOf('|' to 2, '-' to 3, 'F' to 5, '7' to 7, 'L' to 11, 'J' to 13)

/** Solves https://open.kattis.com/problems/Day9PeacefulParlor2026 */
internal fun Day9PeacefulParlor2026(inputStream: InputStream): String {
    val scanner = InputReader(inputStream)
    val input = generateSequence { scanner.nextString() }.toList()
    g = Grid(input)
    g.deleteNodesWithData('#')
    while (true) {
        // g.print()
        g.connectWithRule(::rule)
        val spotsWith2Neighbours = g.nodes()
            .filter { t -> t.data == '.' && (g.neighbours(t).run { size == 2 || count { it.data != '.' } == 2 }) }
        if (spotsWith2Neighbours.isEmpty())
            break
        spotsWith2Neighbours.forEach { u ->
            val pipe = neededPipe(u)
            g.addNode(u.copy(data = pipe))
        }
    }
    var ans = 0L
    g.nodes().forEach { t->
        ans += (pipeTime[t.data] ?: 0) * (1 + t.x * 1000 + t.y)
    }
    return ans.toString()
}

private fun rule(t: Tile) = when (t.data) {
    '|' -> listOfNotNull(northNode(g, t), southNode(g, t))
    '-' -> listOfNotNull(eastNode(g, t), westNode(g, t))
    'L' -> listOfNotNull(northNode(g, t), eastNode(g, t))
    'J' -> listOfNotNull(northNode(g, t), westNode(g, t))
    '7' -> listOfNotNull(southNode(g, t), westNode(g, t))
    'F' -> listOfNotNull(eastNode(g, t), southNode(g, t))
    '.' -> listOfNotNull(northNode(g, t), eastNode(g, t), westNode(g, t), southNode(g, t)).sortedBy { it.data == '.' }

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

private fun neededPipe(u: Tile): Char {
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
