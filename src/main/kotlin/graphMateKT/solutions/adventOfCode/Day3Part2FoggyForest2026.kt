package graphMateKT.solutions.adventOfCode

import fastInputReader.InputReader
import graphMateKT.Tile
import graphMateKT.graphClasses.Grid
import java.io.InputStream

internal fun main() {
    val ans = Day3Part2FoggyForest2026(System.`in`)
    println(ans)
    System.out.flush()
}

/** Solves https://open.kattis.com/problems/Day3Part2FoggyForest2026 */
internal fun Day3Part2FoggyForest2026(inputStream: InputStream): String {
    val scanner = InputReader(inputStream)
    val input = generateSequence { scanner.nextString() }.toList()
    val grid = Grid(input)
    grid.deleteNodesWithData('.')
    val nodes = grid.nodes()
    val squares = mutableSetOf<List<Tile>>()
    repeat(nodes.size) { i ->
        for (j in i + 1 until nodes.size) {
            for (k in j + 1 until nodes.size) {
                val (A, B, C) = listOf(nodes[i], nodes[j], nodes[k])
                val (ab2, bc2, ac2) = listOf(
                    (A.x - B.x).let { it * it } + (A.y - B.y).let { it * it },
                    (A.x - C.x).let { it * it } + (A.y - C.y).let { it * it },
                    (B.x - C.x).let { it * it } + (B.y - C.y).let { it * it }
                ).sorted()
                if (ab2 + bc2 == ac2) {
                    val Dx = A.x + C.x - B.x
                    val Dy = A.y + C.y - B.y
                    val ad2 = (A.x - Dx).let { it * it } + (A.y - Dy).let { it * it }
                    val cd2 = (C.x - Dx).let { it * it } + (C.y - Dy).let { it * it }
                    if (setOf(ab2, bc2, ad2, cd2).count() > 1)
                        continue
                    grid.xy2NodeOrNull(Dx, Dy)?.let { D ->
                        squares.add(
                            listOf(A, B, C, D).sortedWith(
                                compareBy({ it.x }, { it.y })
                            )
                        )
                    }
                }
            }
        }
    }
    return squares.size.toString()
}
