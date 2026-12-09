package graphMateKT.solutions.adventOfCode

import fastInputReader.InputReader
import graphMateKT.graphClasses.Grid
import java.io.InputStream

internal fun main() {
    val ans = Day3FoggyForest2026(System.`in`)
    println(ans)
    System.out.flush()
}

/** Solves https://open.kattis.com/problems/Day3FoggyForest2026 */
internal fun Day3FoggyForest2026(inputStream: InputStream): String {
    val scanner = InputReader(inputStream)
    val input = generateSequence { scanner.nextString() }.toList()
    val grid = Grid(input)
    grid.deleteNodesWithData('.')
    var ans = 0
    with(grid) {
        nodes().forEach { t ->
            for (i in 1 until grid.width) {
                val potentialSquare = listOfNotNull(
                    t,
                    xy2NodeOrNull(t.x + i, t.y),
                    xy2NodeOrNull(t.x, t.y + i),
                    xy2NodeOrNull(t.x + i, t.y + i)
                    )
                if (potentialSquare.size == 4) {
                    ans++
                }
            }
        }
    }
    return ans.toString()
}
