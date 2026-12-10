package graphMateKT.graphClasses

import graphMateKT.GridComponents
import graphMateKT.Tile
import graphMateKT.graphAlgorithms.DFS

/** A general graph class that represents a 2D grid structure of nodes.
 *
 * It uses the data class:
 * `Tile(val x: Int, val y: Int, val data: Any? = null)`
 * to represent nodes of any datatype, where each node also has x and y coordinates.
 *
 * The grid can be created in two ways:
 * - By specifying a `width` and `height`, optionally initializing it with tiles that has `data=null`.
 * - By passing a list of strings, where each string represents a row, and all strings must have the same length.
 *
 * The Grid class supports the same algorithms as the Graph class. Additionally, it
 * provides methods for connecting nodes in the grid without explicitly adding edges:
 * - `.connectGridDefault()` connects each node to its neighbors in the up, down, left, and right directions, if they exist.
 * - `.connectWithRule(::yourCustomFunction)` (or `.connectWithRule { yourLambda }`) allows custom connections, where the function
 *   takes a `Tile` and returns a `List<Tile>` to connect to.
 *
 * <i>Example usage:</i>
 *
 * ```
 * val grid = Grid(100,100)
 * grid.connectGridDefault()
 * grid.bfs(Tile(50,50))
 * grid.visualizeGrid()
 * ```
 * <i>String constructor and custom connections example usage:</i>
 *
 * ```
 * val stringList = listOf(
 * "0#4",
 * "123",
 * "234"
 * )
 * val grid = Grid(stringList)
 * grid.deleteNodesWithData('#')
 * grid.connectWithRule { t ->
 *     grid.getStraightNeighbours(t).filter { it.x > t.x || it.y > t.y } // connect right and down
 * }
 * grid.bfs(Tile(0, 0))
 * grid.visualizeGrid()
 * ```
 *
 * @param width The width of the grid (number of columns).
 * @param height The height of the grid (number of rows).
 * @param initWithDatalessTiles If `true`, initializes the grid with empty tiles.
 * @param debugTimeUse If `true`, prints the time use of algorithms to standard error. Defaults to `false`.
 * small part of a large grid. Defaults to `false`. */
class Grid(val width: Int, val height: Int, initWithDatalessTiles: Boolean = true, debugTimeUse: Boolean = false) :
    BaseGraph<Tile>(width * height, debugTimeUse) {
    private val gridSize = width * height
    private val nodes = MutableList<Tile?>(gridSize) { null }
    private var activeNodes = listOf<Tile>()
    private var activeNodesNeedUpdating = true

    /** Construct the grid from a list of strings, where each string represents a row in the grid, and each character, a node.
     *
     * Sets the grid height to the list size and the width to the length of the first string.
     * Requires that all strings have the same length. If some cells should be deleted,
     * `deleteNodeAtXY(x,y)` or `deleteNodesWithData(data)` can be used after the grid is created.
     *
     * @param stringGrid A list of strings representing the grid
     * @param debugTimeUse If `true`, the time taken by each graph algorithm is printed to the standard error stream. Defaults to `false`.
     * */
    constructor(stringGrid: List<String>, debugTimeUse: Boolean = false) : this(
        stringGrid[0].length,
        stringGrid.size,
        false,
        debugTimeUse,
    ) {
        require(stringGrid.all { it.length == width })
        { "All lines in the string grid must have the same length" }
        stringGrid.forEachIndexed { y, line ->
            line.forEachIndexed { x, c ->
                val t = Tile(x, y, c)
                val id = node2Id(t)
                nodes[id] = t
            }
        }
    }

    init {
        if (initWithDatalessTiles) {
            for (y in 0 until height) {
                for (x in 0 until width) {
                    addNode(Tile(x, y))
                }
            }
        }
    }


    /** Adds (or replaces) the tile at the node's (x, y) coordinates. Can also be used to restore a deleted tile.
     *
     * NOTE: For performance, the coordinates are not validated. An x outside 0 until width, with a valid y, overwrites
     * a tile on another row.
     * @param node The tile to add
     * @throws IndexOutOfBoundsException If `x + y * width` is outside the grid (0 until width * height). */
    override fun addNode(node: Tile) {
        val id = node2Id(node)
        nodes[id] = node
        activeNodesNeedUpdating = true
    }

    override fun node2IdOrNull(node: Tile): Int? = xy2Id(node.x, node.y)
    override fun node2Id(node: Tile) = node.x + node.y * width
    override fun id2NodeOrNull(id: Int) = nodes.getOrNull(id)
    override fun id2Node(id: Int): Tile = nodes.getOrNull(id) ?: error("Node with ID $id not found in grid")

    /** Adds a directed edge from node1 to node2. Tiles are matched by their (x, y) coordinates, so `data` is ignored.
     *
     *  NOTE: For performance, the tiles are not validated. Both must be within grid bounds and not deleted,
     *  otherwise the behavior is undefined.
     *
     * @param node1 The starting tile of the edge.
     * @param node2 The ending tile of the edge.
     * @param weight The weight of the edge, for example used to calculate distances with shortestPathsFrom. Defaults to 1.0.
     * @throws IllegalStateException If a tile is outside the grid or has been deleted. */
    override fun addEdge(node1: Tile, node2: Tile, weight: Double) {
        val u = node2Id(node1)
        val v = node2Id(node2)
        edges.addEdge(u, v, weight)
        edgesCount++
        adjacencyListIsFinalized = false
    }

    override fun nodes(): List<Tile> {
        if (activeNodesNeedUpdating) {
            activeNodes = nodes.filterNotNull()
            activeNodesNeedUpdating = false
        }
        return activeNodes
    }

    override fun topologicalSort() =
        finalizeAdjacencyListIfNeeded(true).run {
            DFS(adjacencyList).topologicalSort(deleted()).map { id2Node(it) }.also {
                finalPath = it
            }
        }

    override fun stronglyConnectedComponents(): GridComponents =
        finalizeAdjacencyListIfNeeded(true).run {
            DFS(adjacencyList).stronglyConnectedComponents(deleted())
        }
            .map { component -> component.mapNotNull { id2NodeOrNull(it) } }

    private fun deleted() = BooleanArray(nodes.size) { nodes[it] == null }

    private fun xyInRange(x: Int, y: Int) = x in 0 until width && y in 0 until height
    private fun xy2Id(x: Int, y: Int) =
        if (xyInRange(x, y)) (x + y * width).let { if (gridHasId(it)) it else null } else null

    /** Retrieves the `Tile` node at the specified (x, y) coordinates, if it exists.
     *
     * @param x The x-coordinate of the node.
     * @param y The y-coordinate of the node.
     * @return The `Tile` node at the given coordinates, or `null` if no node exists at the specified location. */
    fun xy2NodeOrNull(x: Int, y: Int) = xy2Id(x, y)?.let { id2NodeOrNull(it) }

    /** Retrieves the `Tile` node at the specified (x, y) coordinates.
     *
     * @param x The x-coordinate of the node.
     * @param y The y-coordinate of the node.
     * @return The `Tile` node at the given coordinates.
     * @throws IllegalStateException if no node is found at coordinates (x, y) */
    fun xy2Node(x: Int, y: Int) = xy2Id(x, y)?.let { id2Node(it) } ?: error("No node found at coordinates ($x, $y)")
    private fun gridHasId(id: Int) = nodes.getOrNull(id) != null
    private fun deleteNodeId(id: Int) {
        require(edgesCount == 0 && !adjacencyList.isDynamic) { "Deleting nodes after edges are added is not supported" }
        activeNodesNeedUpdating = true
        nodes[id] = null
    }

    /** Returns the first tile in the grid (row-wise from left to right) that contains the requested data.
     *
     * @param data The value to look for in the grid.
     * @return The first matching tile.
     * @throws NoSuchElementException If no tile with matching data exists. */
    fun firstNodeWithData(data: Any) = nodes.first { it?.data == data }!!

    /** Deletes the node at the specified (x, y) coordinates in the grid.
     *
     * If the coordinates are outside the grid, or the node is already deleted, a warning is printed, and no action is taken.
     *
     * @param x The x-coordinate of the node to delete.
     * @param y The y-coordinate of the node to delete.
     * @throws IllegalArgumentException Called the function after edges have been added to the grid is not supported */
    fun deleteNodeAtXY(x: Int, y: Int) {
        val id = xy2Id(x, y) ?: run {
            System.err.println("Warning, coordinates ($x, $y) are outside the grid")
            return
        }
        deleteNodeId(id)
    }

    /** Deletes all nodes in the grid that have the specified data. Deleted nodes are not considered neighbours of nodes.
     * @param data The data value to match for deletion.
     * @throws IllegalArgumentException Called the function after edges have been added to the grid is not supported */
    fun deleteNodesWithData(data: Any?) {
        nodes.indices.forEach { i ->
            if (nodes[i]?.data == data) {
                deleteNodeId(i)
            }
        }
    }

    /** Retrieves the straight (orthogonal) neighbors of the given tile.
     *
     * The neighbors are the tiles directly above, to the left, to the right and below the given tile, in that order,
     * if they exist within the grid boundaries and are not deleted.
     *
     * @param t The tile for which to retrieve the straight neighbors.
     * @return A list of straight neighbors of the given tile, or an empty list if no neighbors exist. */
    fun getStraightNeighbours(t: Tile) =
        listOfNotNull(
            xy2NodeOrNull(t.x, t.y - 1),
            xy2NodeOrNull(t.x - 1, t.y),
            xy2NodeOrNull(t.x + 1, t.y),
            xy2NodeOrNull(t.x, t.y + 1),
        )

    /** Retrieves the diagonal neighbors of the given tile.
     *
     * The diagonal neighbors are the tiles located at the top-left, top-right, bottom-left, and bottom-right
     * relative to the given tile, if they exist within the grid boundaries and are not deleted.
     *
     * @param t The tile for which to retrieve the diagonal neighbors.
     * @return A list of diagonal neighbors of the given tile, or an empty list if no neighbors exist. */
    fun getDiagonalNeighbours(t: Tile) = listOfNotNull(
        xy2NodeOrNull(t.x - 1, t.y - 1),
        xy2NodeOrNull(t.x + 1, t.y - 1),
        xy2NodeOrNull(t.x - 1, t.y + 1),
        xy2NodeOrNull(t.x + 1, t.y + 1),
    )

    /** Retrieves all neighbors (both straight and diagonal) of the given tile.
     *
     * The neighbors include tiles directly above, below, to the left, to the right,
     * as well as diagonally adjacent tiles (top-left, top-right, bottom-left, bottom-right),
     * if they exist within the grid boundaries and are not deleted.
     *
     * @param t The tile for which to retrieve all neighbors.
     * @return A list of all neighbors of the given tile, or an empty list if no neighbors exist. */
    fun getAllNeighbours(t: Tile) = getStraightNeighbours(t) + getDiagonalNeighbours(t)

    /** Connects all nodes in the grid with their straight neighbours, i.e. top, down, left, right neighbours,
     * if they exist within the grid boundaries and have not been deleted.*/
    fun connectGridDefault() {
        nodes().forEach { u ->
            getStraightNeighbours(u).forEach { v ->
                addEdge(u, v)
            }
        }
    }

    /** Create a new grid with the same tiles as the original. Edges and other properties are not copied. */
    fun copy() = this.let { g ->
        Grid(width, height, false).apply {
            g.nodes().forEach { addNode(it) }
        }
    }

    /** Grids are equal if they have the same tiles. Edges, rules and search results are ignored. */
    override fun equals(other: Any?) = other is Grid && nodes == other.nodes
    override fun hashCode() = nodes.hashCode()

    /** Print the content of the grid, tile by tile, to the standard error stream*/
    override fun print() {
        val padding = nodes().maxOf { it.data.toString().length }
        nodes.forEachIndexed { id, t ->
            if (id > 0 && id % width == 0)
                System.err.println()
            System.err.print(String.format("%-${padding}s", t?.data ?: " "))
        }
        System.err.println()
    }
}
