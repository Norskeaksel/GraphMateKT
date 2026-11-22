import graphMateKT.Tile
import graphMateKT.graphClasses.Grid
import graphMateKT.graphics.gridGraphics.visualizeGrid
import kotlin.math.abs
import kotlin.time.measureTime

private val cheatPaths = mutableSetOf<Pair<Tile, Tile>>()

fun main() {
    val input = generateSequence { readlnOrNull() }.toList()
    val grid = Grid(input.map { it + it })
    val originalWidth = grid.width / 2

    grid.connectWithRule { t ->
        val (walls, tracks) = grid.getStraightNeighbours(t).partition { it.data == '#' }
        tracks + walls.mapNotNull { wall ->
            grid.xy2NodeOrNull(wall.x + originalWidth, wall.y)
                .takeIf { cheat -> !cheatPaths.contains(t to cheat) && t.x < originalWidth }
        }.flatMap { cheat ->
            buildList {
                add(cheat)
                (-19..19).forEach { dx ->
                    (-19..19).forEach { dy ->
                        val newX = cheat.x + dx
                        if (abs(dx) + abs(dy) < 20 && newX > originalWidth) {
                            grid.xy2NodeOrNull(cheat.x + dx, cheat.y + dy)?.let {
                                if (t to it !in cheatPaths) {
                                    add(it)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
    val start = grid.nodes().first { it.data == 'S' }
    val fairTarget = grid.nodes().first { it.data == 'E' }
    val cheatTarget = grid.nodes().last { it.data == 'E' }
    grid.shortestPathsFrom(start, fairTarget)
    val fairDistance = grid.distanceTo(fairTarget)
    println("Fair distance: $fairDistance")
    var c = 0
    val time = measureTime {
        while (true) {
            grid.bfs(start, cheatTarget)
            val finalPath = grid.finalPath()!!
            val timeSaved = fairDistance - finalPath.zipWithNext { a, b -> abs(a.x - b.x) + abs(a.y - b.y) }
                .sumOf { if (it == 1) 1 else abs(it - originalWidth) }
            if (timeSaved < 100)
                break
            if (c++ % 1000 == 0) {
                println("Time saved: $timeSaved")
            }

            val cheat = grid.finalPath()!!.windowed(2).first { (a, b) -> a.x < b.x - 1 }.run { first() to last() }
            cheatPaths.add(cheat)
        }
    }
    println("Time spent = ${time.inWholeHours}\nFinal answer = $c")
    grid.visualizeGrid(startPaused = true)
}
