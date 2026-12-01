package com.sfu.Pathfinding;

import com.sfu.Game;

import java.util.ArrayList;
/**
 * The {@code Pathfinder} class is responsible for finding the shortest path between a start node and a goal node
 * in a grid-based environment using the A* pathfinding algorithm. It works with a grid of {@code Node} objects,
 * considers obstacles and traversable areas, and tracks the path to the goal.
 */
public class Pathfinder {

    Game game;
    Node[][] node;
    ArrayList<Node> openList = new ArrayList<>();
    ArrayList<Node> pathList = new ArrayList<>();
    Node startNode, goalNode, currentNode;
    boolean reached = false;
    int step = 0;

    int considerXColumns = 7;
    int considerYRows = 6;
    /**
     * Constructs a {@code Pathfinder} object for a given game.
     * It initializes the nodes for the grid and prepares them for pathfinding.
     *
     * @param game The game object that provides the grid size and other game-related data.
     */
    public Pathfinder(Game game) {
        this.game = game;
        instantiateNodes();
    }
    /**
     * Initializes the grid of nodes based on the number of rows and columns in the game.
     * Each node represents a point in the grid and is initially unconfigured.
     */
    private void instantiateNodes(){

        node = new Node[game.getRows()][game.getColumns()];

        for(int row = 0; row < game.getRows(); row++){
            for(int column = 0; column < game.getColumns(); column++){
                node[row][column] = new Node(row, column);
            }
        }
    }
    /**
     * Resets the state of nodes within the specified range. This includes clearing the open, visited, and solid states
     * of the nodes and resetting the pathfinding progress.
     *
     * @param bottomNodeIndex The starting row index of the reset range.
     * @param topNodeIndex The ending row index of the reset range.
     * @param leftNodeIndex The starting column index of the reset range.
     * @param rightNodeIndex The ending column index of the reset range.
     */
    public void resetNodes(int bottomNodeIndex, int topNodeIndex, int leftNodeIndex, int rightNodeIndex){

        for(int row = bottomNodeIndex; row <= topNodeIndex; row++) {
            for (int column = leftNodeIndex; column <= rightNodeIndex; column++) {
                node[row][column].open = false;
                node[row][column].visited = false;
                node[row][column].solid = false;
            }
        }

        openList.clear();
        pathList.clear();
        reached = false;
        step = 0;
    }
    /**
     * Sets up the nodes for pathfinding between the start and goal positions.
     * It adjusts the node indices to account for the traversable area and sets the properties of the nodes,
     * including whether they are solid or open.
     *
     * @param startColumn The column index of the start node.
     * @param startRow The row index of the start node.
     * @param goalColumn The column index of the goal node.
     * @param goalRow The row index of the goal node.
     */
    public void setNodes(int startColumn, int startRow, int goalColumn, int goalRow){

        // these indexes can possibly < 0 or > rows/columns, but since there are barrier walls
        // enemies will always be 5 rows away from the edge and 10 columns away from the edge
        int bottomNodeIndex = startRow - considerYRows;
        int topNodeIndex = startRow + considerYRows;
        int leftNodeIndex = startColumn - considerXColumns;
        int rightNodeIndex = startColumn + considerXColumns;

        if (bottomNodeIndex < 0){
            bottomNodeIndex = 0;
        }

        if (leftNodeIndex < 0){
            leftNodeIndex = 0;
        }

        if (rightNodeIndex >= game.getColumns()){
            rightNodeIndex = game.getColumns() - 1;
        }

        if (topNodeIndex >= game.getRows()){
            topNodeIndex = game.getRows() - 1;
        }



        resetNodes(bottomNodeIndex, topNodeIndex, leftNodeIndex, rightNodeIndex);

        startNode = node[startRow][startColumn];
        currentNode = startNode;
        goalNode = node[goalRow][goalColumn];
        openList.add(startNode);



        for(int row = bottomNodeIndex; row <= topNodeIndex; row++){
            for(int column = leftNodeIndex; column < rightNodeIndex; column++){
                node[row][column].solid = game.locationNotTraversable(row, column);
                setCost(node[row][column]);
            }
        }
    }
    /**
     * Calculates the cost values for a given node. This includes:
     * <ul>
     *   <li>{@code gCost}: The cost from the start node to this node.</li>
     *   <li>{@code hCost}: The estimated cost from this node to the goal node.</li>
     *   <li>{@code fCost}: The total cost, which is the sum of {@code gCost} and {@code hCost}.</li>
     * </ul>
     *
     * @param node The node for which the cost is calculated.
     */
    private void setCost(Node node) {

        int xDistance = Math.abs(node.getColumn() - startNode.getColumn());
        int yDistance = Math.abs(node.getRow() - startNode.getRow());
        node.gCost = xDistance + yDistance;

        xDistance = Math.abs(node.getColumn() - goalNode.getColumn());
        yDistance = Math.abs(node.getRow() - goalNode.getRow());
        node.hCost = xDistance + yDistance;

        node.fCost = node.gCost + node.hCost;
    }
    /**
     * Performs the A* pathfinding algorithm to find a path from the start node to the goal node.
     * The search continues until a path is found or the step limit is reached.
     *
     * @return {@code true} if a path to the goal was found, {@code false} otherwise.
     */
    public boolean search(){

        while(!reached && step < 500){

            int column = currentNode.getColumn();
            int row = currentNode.getRow();

            currentNode.visited = true;
            openList.remove(currentNode);
            // Open the neighboring nodes of the current node
            if(row - 1 >= 0){
                openNode(node[row-1][column]);
            }
            if(column - 1 >= 0){
                openNode(node[row][column-1]);
            }
            if(row + 1 < game.getRows()){
                openNode(node[row+1][column]);
            }
            if(column + 1 < game.getColumns()){
                openNode(node[row][column+1]);
            }

            int bestNodeIndex = 0;
            int bestNodeFCost = 999;

            for(int i = 0; i < openList.size(); i++){
                Node node = openList.get(i);
                if(node.fCost < bestNodeFCost){
                    bestNodeIndex = i;
                    bestNodeFCost = node.fCost;
                }
                else if(node.fCost == bestNodeFCost){
                    if(node.gCost < openList.get(bestNodeIndex).gCost){
                        bestNodeIndex = i;
                    }
                }
            }

            if(openList.isEmpty()){
                break;
            }

            currentNode = openList.get(bestNodeIndex);

            if(currentNode == goalNode){
                reached = true;
                trackThePath();
            }
            step++;
        }
        return reached;
    }
    /**
     * Marks a neighboring node as open, sets it as the child of the current node,
     * and adds it to the open list if it is not solid, visited, or already open.
     *
     * @param node The neighboring node to be opened.
     */
    private void openNode(Node node){

        if(!node.open && !node.visited && !node.solid){
            node.open = true;
            node.parent = currentNode;
            openList.add(node);
        }
    }
    /**
     * Tracks the path from the goal node back to the start node by following the parent nodes.
     * The path is stored in the {@code pathList} in reverse order.
     */
    private void trackThePath() {
        Node current = goalNode;
        while(current != startNode){
            pathList.add(0,current);
            current = current.parent;
        }
    }
    /**
     * Returns the list of nodes that make up the path from the start node to the goal node.
     *
     * @return An {@code ArrayList} containing the nodes in the path.
     */
    public ArrayList<Node> getPathList() {
        return pathList;
    }
}
