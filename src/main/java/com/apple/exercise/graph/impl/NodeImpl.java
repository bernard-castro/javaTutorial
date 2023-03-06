package com.apple.exercise.graph.impl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import com.apple.exercise.graph.Node;

/**
 * Implementation of Node interface
 * 
 * DESIGN CONSIDERATIONS:
 * 
 * Graph Requirements:
 *    12 people were used who are represented by a number in
 *    each node.  Each node has at least 3 first level connections
 *    to other nodes in the graph.  The graph should be cyclic.
 *    Below is the figure representation of the requirement:
 * 
 *    1 _ 3 _ 5 _ 7 _ 9 _ 11
 *    |\ /|\ /|\ /|\ /|\ /|
 *    | X | X | X | X | X |
 *    |/_\|/_\|/_\|/_\|/_\|
 *    2   4   6   8   10  12
 *  
 * 1. Implement a function that traverses the graph and returns a 
 *    map that consists of all people in the graph as "keys" that 
 *    map to a list of all associated connections up to a certain depth.
 *    
 *    Recursive function was created to satisfy the requirement
 *    
 * 2. Implement a function that traverses the graph and returns whether 
 *    or not two people are "connected" and what "level" (or depth) the 
 *    connection is within the graph.
 *    
 *    int maxDepth was introduced to meet this requirement.  For a
 *    cyclic graph, there multiple answers. However, the implementation
 *    only returns the minimum depth so for the figure above, we are 
 *    seeing 5 minimum depth from 1 to 12 or 1 to 11.  Therefore,
 *    when constructing the nodes, maximum depth should be greater than 5.
 * 
 *    List<Integer> depths was also introduced since there are a to many possible depths.
 *    We return only the minimum and this object will serve as a storage
 *    for later comaprison.
 *    
 *    Recursive function was created to satisfy the requirement
 * 
 * 
 * @author Bernard Castro
 * 
 */
public class NodeImpl implements Node {

    /** name of the Node **/
    private String name;

    /** Children of the Node **/
    private Set<Node> children;

    /** Maximum depth for traversing **/
    private int maxDepth;

    /** List of all possible depths **/
    private List<Integer> depths;

    /**
     * @param name
     */
    public NodeImpl(String name, int maxDepth) {
        super();
        this.name = name;
        this.maxDepth = maxDepth;
        children = new HashSet<Node>();
    }

    public String name() {
        return name;
    }

    public Set<Node> children() {
        return children;
    }

    /**
     * Traverses the graph and returns a  map that consists of all people 
     * in the graph as "keys" that map to a list of all associated 
     * connections up to a certain depth.
     * 
     * @param node The Node to be processed for connections
     * @param depth The depth of connections
     * @return A map of the Node and List of its connections
     */
    public Map<Node, List<Node>> findConnections(Node node, int depth) {
        Map<Node, List<Node>> map = new HashMap<Node, List<Node>>();
        Set<Node> set = new HashSet<Node>();
        recurseFindConnections(node.children(), set, depth, 1);
        List<Node> list = new ArrayList<Node>();
        list.addAll(set);
        map.put(node, list);
        return map;
    }

    /**
     * Implement a function that traverses the graph and 
     * returns whether or not two people are "connected" 
     * and what "level" (or depth) the connection is 
     * within the graph.
     * 
     * @param node1 The origin Node
     * @param node2 The destination Node
     * @return The smallest depth of connection
     */
    public int connected(Node node1, Node node2) {
        depths = new ArrayList<Integer>();

        this.recurseConnected(node1.name(), node2.name(), node1, 1);

        if (depths.isEmpty()) {
            return -1;
        } else {
            int min = maxDepth + 1;
            for (Integer i : depths) {
                if (i < min) {
                    min = i;
                }
            }
            return min;

        }
    }

    //======================PRIVATE METHODS=========================//
    /*
     * Recursively add the children of the node to the map.
     */
    private void recurseFindConnections(Set<Node> children, Set<Node> set, int depth, int level) {

        set.addAll(children);
        if (depth > level) {
            for (Node node : children) {
                recurseFindConnections(node.children(), set, depth, level + 1);
            }
        }
    }

    /*
     * Recursively find the level.
     */
    private void recurseConnected(final String node1Name, final String node2Name, Node node,
            Integer depth) {

        if (depth == maxDepth) {
            return;
        }
        for (Node childNode : node.children()) {
            if (node1Name.equals(childNode.name())) {
                continue;
            } else {
                if (node2Name.equals(childNode.name())) {
                    depths.add(depth);
                } else {
                    recurseConnected(node1Name, node2Name, childNode, depth + 1);
                }
            }
        }
    }
}
