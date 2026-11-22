/*import graphMateKT.Tile
import graphMateKT.graphClasses.Grid
import graphMateKT.graphics.gridGraphics.visualizeGrid
import kotlin.collections.flatten
import kotlin.time.measureTime

private val cheatPaths = mutableSetOf<Pair<Tile, Tile>>()

fun main() {
    val input = generateSequence { readlnOrNull() }.toList()
    val fairGrid = Grid(input)
    val start = fairGrid.nodes().first { it.data == 'S' }
    var target = fairGrid.nodes().first { it.data == 'E' }
    val fairDistance = fairGrid.run {
        deleteNodesWithData('#')
        connectGridDefault()
        shortestPathsFrom(start, target)
        distanceTo(target)
    }
    println("Fair distance = $fairDistance")
    val grid = Grid(input.map { it + it })
    target = grid.nodes().last { it.data == 'E' }
    grid.print()
    val shadowGrid = Grid(input.map { it + it })
    repeat(shadowGrid.width / 2) { x ->
        repeat(shadowGrid.height) { y ->
            shadowGrid.deleteNodeAtXY(x, y)
        }
    }
    grid.connectWithRule { node ->
        grid.getStraightNeighbours(node).flatMap {
            if (it.data != '#') {
                listOf(it)
            } else {
                grid.xy2NodeOrNull(y = it.y, x = it.x + grid.width / 2).let { cheatNode ->
                    if (cheatNode == null || cheatPaths.contains(node to cheatNode) || cheatNode.x == grid.width - 1) {
                        emptyList()
                    } else {
                        shadowGrid.bfs(cheatNode, maxDistance = 20.0)
                        shadowGrid.currentVisitedNodes()
                    }
                }
            }
        }
    }
    var c = 0
    val time = measureTime {
        while (true) {
            grid.bfs(start, target)
            val distanceSaved = fairDistance - grid.distanceTo(target)
            if (distanceSaved < 50) {
                break
            }
            if (c++ % 10_000 == 0) {
                println(c)
            }
            cheatPaths.add(grid.finalPath()!!.windowed(2).first { (a, b) -> a.x < b.x - 1 }.run { first() to last() })
        }
    }
    println(c)
    println("Time to get the answer = $time")
    grid.visualizeGrid(screenWidthMultiplier = 3.0)
} */