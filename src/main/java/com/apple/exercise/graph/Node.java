package com.apple.exercise.graph;

import java.util.Set;

/**
 * Interface of code exercise #2
 * 
 * The graph should contain at least 10 people
 * Each person should have at least 3, first level "connections" to 
 * other people in the graph.
 *     --> i.e. Node.children() >= 3 should hold true for all nodes in the graph.
 * The graph should be cyclic
 * 
 * 1. Implement a function that traverses the graph and returns a 
 *    map that consists of all people in the graph as "keys" that 
 *    map to a list of all associated connections up to a certain depth.
 *    
 *    public Map<Node, List<Node>> findConnections(Node node, int depth)
 * 
 * 2. Implement a function that traverses the graph and returns whether 
 *    or not two people are "connected" and what "level" (or depth) the 
 *    connection is within the graph.
 *    
 *    public int connected(Node node1, Node node2)
 * 
 * @author Bernard Castro
 * 
 */
public interface Node {

    /**
     * The getter method for the name of the node
     * 
     * @return The name of the node
     */
    public String name();

    /**
     * The getter method for the children
     * 
     * @return Set of Nodes
     */
    public Set<Node> children();

}
