package graphMateKT.solutions.adventOfCode

import fastInputReader.InputReader
import graphMateKT.graphClasses.Grid
import java.io.InputStream
import kotlin.math.abs

internal fun main() {
    val ans = Day15WarehouseWoes2024Part1(System.`in`)
    println(ans)
    System.out.flush()
}

/** Solves https://adventofcode.com/2024/day/15 part 1*/
internal fun Day15WarehouseWoes2024Part1(inputStream: InputStream): Int {
    val scanner = InputReader(inputStream)
    val gridInput = generateSequence { scanner.nextLine() }.takeWhile { it.isNotBlank() }.toList()
    val grid = Grid(gridInput)
    val commands = generateSequence { scanner.nextString() }.toList().joinToString("").toCharArray()
    var currentPosition = grid.nodes().first { it.data == '@' }
    val c2dxdy = mapOf('^' to (0 to -1), 'v' to (0 to 1), '<' to (-1 to 0), '>' to (1 to 0))
    commands.forEach { c ->
        val (dx, dy) = c2dxdy[c]!!
        grid.connectWithRule { t ->
            if (t.data in listOf('O', '@'))
                listOfNotNull(
                    grid.xy2NodeOrNull(t.x + dx, t.y + dy)
                )
            else emptyList()
        }
        // grid.print()
        grid.dfs(currentPosition)
        grid.currentVisitedNodes().reversed().run {
            if (first().data == '.') {
                forEachIndexed { i, t ->
                    grid.addNode(t.copy(data = if (i == lastIndex) '.'.also { currentPosition = get(i - 1) } else get(
                        i + 1
                    ).data))
                }
            }
        }
        // System.err.println(c)
    }
    grid.print()
    return grid.nodes().sumOf { if (it.data != 'O') 0 else 100 * it.y + it.x }
}

/** Solves https://adventofcode.com/2024/day/15 part2*/
internal fun Day15WarehouseWoes2024Part2(inputStream: InputStream): Int {
    val scanner = InputReader(inputStream)
    val input = generateSequence { scanner.nextLine() }.takeWhile { it.isNotBlank() }.toList()
    val gridInput = input.map { line ->
        line.map {
            when (it) {
                'O' -> "[]"
                '@' -> "@."
                '#' -> "##"
                else -> ".."
            }
        }.joinToString("")
    }

    val grid = Grid(gridInput)
    val commands = generateSequence { scanner.nextString() }.toList().joinToString("").toCharArray()
    var currentPosition = grid.nodes().first { it.data == '@' }
    val c2dxdy = mapOf('^' to (0 to -1), 'v' to (0 to 1), '<' to (-1 to 0), '>' to (1 to 0))
    commands.forEach { c ->
        val (dx, dy) = c2dxdy[c]!!
        grid.connectWithRule { t ->
            if (t.data in listOf('[', ']', '@'))
                listOfNotNull(
                    grid.xy2NodeOrNull(t.x + dx, t.y + dy),
                    when (t.data) {
                        '[' -> grid.xy2NodeOrNull(t.x + 1, t.y)
                        ']' -> grid.xy2NodeOrNull(t.x - 1, t.y)
                        else -> null
                    }
                )
            else emptyList()
        }
        grid.print()
        grid.dfs(currentPosition)
        val nodeWithDistance = grid.currentVisitedNodes().groupBy { t ->
            abs(t.x - currentPosition.x) + abs(t.y - currentPosition.y)
        }
        val maxDistance = nodeWithDistance.keys.max()
        if (nodeWithDistance[maxDistance]!!.any { it.data != '.' }) return@forEach
        for (d in maxDistance downTo 0) {
            nodeWithDistance[d]!!.forEach { t ->
                with(grid) {
                    val previousNode = if (t.data == '@') t.copy(data = '.')
                    else{
                        when (c) {
                            '^' -> xy2Node(t.x, t.y + 1)
                            'v' -> xy2Node(t.x, t.y - 1)
                            '<' -> xy2Node(t.x + 1, t.y)
                            '>' -> xy2Node(t.x - 1, t.y)
                            else -> error("Invalid node $t")
                        }
                    }
                    val currentNode = t.copy(data = previousNode.data)
                    grid.addNode(currentNode)
                    if (previousNode.data == '@') {
                        currentPosition = currentNode
                    }
                }
            }
        }
        System.err.println(c)
    }
    grid.print()
    return grid.nodes().sumOf { if (it.data != 'O') 0 else 100 * it.y + it.x }
}
