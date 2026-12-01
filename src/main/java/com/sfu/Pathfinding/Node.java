package com.sfu.Pathfinding;
/**
 * Represents a node in the pathfinding grid. Each node contains information about its position in the grid,
 * the costs associated with it, and whether it is traversable, visited, or part of the open list in a pathfinding algorithm.
 * It also keeps track of its parent node to help reconstruct the path once the goal is reached.
 */
public class Node {
    /** The parent node of this node, used for path reconstruction. */
    Node parent;
    private final int column;
    private final int row;
    int gCost;
    int hCost;
    int fCost;
    boolean solid;
    boolean open;
    boolean visited;
    /**
     * Constructs a new node at the specified row and column position.
     *
     * @param row The row position of the node in the grid.
     * @param column The column position of the node in the grid.
     */
    public Node(int row, int column) {
        this.column = column;
        this.row = row;
    }
    /**
     * Gets the column of the node.
     *
     * @return The column position of the node.
     */
    public int getColumn() {
        return column;
    }
    /**
     * Gets the row of the node.
     *
     * @return The row position of the node.
     */
    public int getRow() {
        return row;
    }
}
