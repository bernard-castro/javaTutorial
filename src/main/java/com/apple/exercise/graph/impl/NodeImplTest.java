package com.apple.exercise.graph.impl;

import static org.junit.Assert.assertEquals;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;

import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import com.apple.exercise.graph.Node;

/**
 * Test class of NodeImpl class
 * 
 * @author Bernard Castro
 * 
 */
public class NodeImplTest {

    private List<Node> graphOfPeople;

    private final int MAX_DEPTH = 7;

    /*
     *  1 _ 3 _ 5 _ 7 _ 9 _ 11
     *  |\ /|\ /|\ /|\ /|\ /|
     *  | X | X | X | X | X |
     *  |/_\|/_\|/_\|/_\|/_\|
     *  2   4   6   8   10  12
     */
    @Before
    public void init() {
        graphOfPeople = this.createGraphOfPeople();
    }

    @After
    public void destroy() {
        graphOfPeople = null;
    }

    /*
     * The graph should contain at least 10 people
     */
    @Test
    public void containsAtLeast10People() {
        Assert.assertTrue("Size should be at least 10", 10 <= graphOfPeople.size());
    }

    /*
     * Each person should have at least 3, first level 
     * "connections" to other people in the graph.
     */
    @Test
    public void eachNodeHasAtLeastThreeConnections() {
        for (Node node : graphOfPeople) {
            Assert.assertTrue("Connections should be at least 3", 3 <= node.children().size());
        }
    }

    /*
     * The graph should be cyclic
     */
    @Test
    public void cyclic() {
        for (Node node : graphOfPeople) {
            Assert.assertTrue("Every node should be cyclic",
                    this.recurseCyclic(node.name(), node.children()));
        }
    }

    /*
     * Implement a function that traverses the graph and returns a map 
     * that consists of all people in the graph as "keys" that map 
     * to a list of all associated connections up to a certain depth.
     * 
     * NODE01 with depth 1
     * 
     *  1 _ 3
     *  |\ /|
     *  | X |
     *  |/_\|
     *  2   4
     */
    @Test
    public void findConnectionsDepth1() {
        String name = "NODE01";
        int depth = 1;
        NodeImpl node = null;
        for (Node nodeTmp : graphOfPeople) {
            if (name.equals(nodeTmp.name())) {
                node = (NodeImpl) nodeTmp;
                break;
            }
        }
        Map<Node, List<Node>> map = node.findConnections(node, depth);
        List<Node> resultList = map.get(node);
        String names = "";
        for (Node nodeTemp : resultList) {
            names += nodeTemp.name() + ",";
        }
        System.out.println("NODE01,depth 1: " + names.substring(0, names.length()-1));

        List<Node> expectedList = new ArrayList<Node>();
        for (Node nodeTmp : graphOfPeople) {
            if (nodeTmp.name().equals("NODE02") || nodeTmp.name().equals("NODE03")
                    || nodeTmp.name().equals("NODE04")) {
                expectedList.add(nodeTmp);
            }
        }

        assertEquals("Sizes should be equal", expectedList.size(), resultList.size());
        for (Node nodeTmp : expectedList) {
            Assert.assertTrue(resultList.contains(nodeTmp));
        }
    }

    /*
     * Implement a function that traverses the graph and returns a map 
     * that consists of all people in the graph as "keys" that map 
     * to a list of all associated connections up to a certain depth.
     * 
     * NODE01 with depth 2
     * 
     *  1 _ 3 _ 5
     *  |\ /|\ /|
     *  | X | X |
     *  |/_\|/_\|
     *  2   4   6
     */
    @Test
    public void findConnectionsDepth2() {
        String name = "NODE01";
        int depth = 2;
        NodeImpl node = null;
        for (Node nodeTmp : graphOfPeople) {
            if (name.equals(nodeTmp.name())) {
                node = (NodeImpl) nodeTmp;
                break;
            }
        }
        Map<Node, List<Node>> map = node.findConnections(node, depth);
        List<Node> resultList = map.get(node);
        String names = "";
        for (Node nodeTemp : resultList) {
            names += nodeTemp.name() + ",";
        }
        System.out.println("NODE01,depth 2: " + names.substring(0, names.length()-1));

        List<Node> expectedList = new ArrayList<Node>();
        for (Node nodeTmp : graphOfPeople) {
            if (nodeTmp.name().equals("NODE01") || nodeTmp.name().equals("NODE02")
                    || nodeTmp.name().equals("NODE03") || nodeTmp.name().equals("NODE04")
                    || nodeTmp.name().equals("NODE05") || nodeTmp.name().equals("NODE06")) {
                expectedList.add(nodeTmp);
            }
        }

        assertEquals("Sizes should be equal", expectedList.size(), resultList.size());
        for (Node nodeTmp : expectedList) {
            Assert.assertTrue(resultList.contains(nodeTmp));
        }
    }

    /*
     * Implement a function that traverses the graph and 
     * returns whether or not two people are "connected" 
     * and what "level" (or depth) the connection is 
     * within the graph.
     * 
     * NODE01 to NODE03
     * 
     *  1 _ 3 _ 5
     *  |\ /|\ /|
     *  | X | X |
     *  |/_\|/_\|
     *  2   4   6
     */
    @Test
    public void connected01To03() {
        String nodeName1 = "NODE01";
        String nodeName2 = "NODE03";
        NodeImpl node1 = null;
        for (Node nodeTmp : graphOfPeople) {
            if (nodeName1.equals(nodeTmp.name())) {
                node1 = (NodeImpl) nodeTmp;
                break;
            }
        }
        NodeImpl node2 = null;
        for (Node nodeTmp : graphOfPeople) {
            if (nodeName2.equals(nodeTmp.name())) {
                node2 = (NodeImpl) nodeTmp;
                break;
            }
        }
        int depth = node1.connected(node1, node2);
        assertEquals("NODE01 to NODE03 is 1", 1, depth);
    }

    /*
     * Implement a function that traverses the graph and 
     * returns whether or not two people are "connected" 
     * and what "level" (or depth) the connection is 
     * within the graph.
     * 
     * NODE01 to NODE06
     * 
     *  1 _ 3 _ 5
     *  |\ /|\ /|
     *  | X | X |
     *  |/_\|/_\|
     *  2   4   6
     */
    @Test
    public void connected01To06() {
        String nodeName1 = "NODE01";
        String nodeName2 = "NODE06";
        NodeImpl node1 = null;
        for (Node nodeTmp : graphOfPeople) {
            if (nodeName1.equals(nodeTmp.name())) {
                node1 = (NodeImpl) nodeTmp;
                break;
            }
        }
        NodeImpl node2 = null;
        for (Node nodeTmp : graphOfPeople) {
            if (nodeName2.equals(nodeTmp.name())) {
                node2 = (NodeImpl) nodeTmp;
                break;
            }
        }
        int depth = node1.connected(node1, node2);
        assertEquals("NODE01 to NODE06 is 2", 2, depth);
    }

    /*
     * Implement a function that traverses the graph and 
     * returns whether or not two people are "connected" 
     * and what "level" (or depth) the connection is 
     * within the graph.
     * 
     * NODE01 to NODE11
     * 
     *  1 _ 3 _ 5 _ 7 _ 9 _ 11
     *  |\ /|\ /|\ /|\ /|\ /|
     *  | X | X | X | X | X |
     *  |/_\|/_\|/_\|/_\|/_\|
     *  2   4   6   8   10  12
     */
    @Test
    public void connected01To11() {
        String nodeName1 = "NODE01";
        String nodeName2 = "NODE11";
        NodeImpl node1 = null;
        for (Node nodeTmp : graphOfPeople) {
            if (nodeName1.equals(nodeTmp.name())) {
                node1 = (NodeImpl) nodeTmp;
                break;
            }
        }
        NodeImpl node2 = null;
        for (Node nodeTmp : graphOfPeople) {
            if (nodeName2.equals(nodeTmp.name())) {
                node2 = (NodeImpl) nodeTmp;
                break;
            }
        }
        int depth = node1.connected(node1, node2);
        assertEquals("NODE01 to NODE11 is 5", 5, depth);
    }

    /*
     * Implement a function that traverses the graph and 
     * returns whether or not two people are "connected" 
     * and what "level" (or depth) the connection is 
     * within the graph.
     * 
     * NODE01 to NODE15
     * 
     */
    @Test
    public void connected01To15() {
        String nodeName1 = "NODE01";
        String nodeName2 = "NODE15";
        NodeImpl node1 = null;
        for (Node nodeTmp : graphOfPeople) {
            if (nodeName1.equals(nodeTmp.name())) {
                node1 = (NodeImpl) nodeTmp;
                break;
            }
        }
        NodeImpl node2 = new NodeImpl(nodeName2, MAX_DEPTH);

        int depth = node1.connected(node1, node2);
        assertEquals("NODE01 to NODE15 is -1", -1, depth);
    }

    //======================PRIVATE METHODS=================================//
    /*
     * This will create a graph of nodes as shown below.
     * Number are used to represent people for readability.
     * 
     *  1 _ 3 _ 5 _ 7 _ 9 _ 11
     *  |\ /|\ /|\ /|\ /|\ /|
     *  | X | X | X | X | X |
     *  |/_\|/_\|/_\|/_\|/_\|
     *  2   4   6   8   10  12
     */
    private List<Node> createGraphOfPeople() {

        List<Node> graphOfPeople = new LinkedList<Node>();

        Node n01 = new NodeImpl("NODE01", MAX_DEPTH);
        Node n02 = new NodeImpl("NODE02", MAX_DEPTH);
        Node n03 = new NodeImpl("NODE03", MAX_DEPTH);
        Node n04 = new NodeImpl("NODE04", MAX_DEPTH);
        Node n05 = new NodeImpl("NODE05", MAX_DEPTH);
        Node n06 = new NodeImpl("NODE06", MAX_DEPTH);
        Node n07 = new NodeImpl("NODE07", MAX_DEPTH);
        Node n08 = new NodeImpl("NODE08", MAX_DEPTH);
        Node n09 = new NodeImpl("NODE09", MAX_DEPTH);
        Node n10 = new NodeImpl("NODE10", MAX_DEPTH);
        Node n11 = new NodeImpl("NODE11", MAX_DEPTH);
        Node n12 = new NodeImpl("NODE12", MAX_DEPTH);

        n01.children().add(n02);
        n01.children().add(n03);
        n01.children().add(n04);
        graphOfPeople.add(n01);

        n02.children().add(n01);
        n02.children().add(n03);
        n02.children().add(n04);
        graphOfPeople.add(n02);

        n03.children().add(n01);
        n03.children().add(n02);
        n03.children().add(n04);
        n03.children().add(n06);
        n03.children().add(n05);
        graphOfPeople.add(n03);

        n04.children().add(n02);
        n04.children().add(n01);
        n04.children().add(n03);
        n04.children().add(n05);
        n04.children().add(n06);
        graphOfPeople.add(n04);

        n05.children().add(n03);
        n05.children().add(n04);
        n05.children().add(n06);
        n05.children().add(n08);
        n05.children().add(n07);
        graphOfPeople.add(n05);

        n06.children().add(n04);
        n06.children().add(n03);
        n06.children().add(n05);
        n06.children().add(n07);
        n06.children().add(n08);
        graphOfPeople.add(n06);

        n07.children().add(n05);
        n07.children().add(n06);
        n07.children().add(n08);
        n07.children().add(n10);
        n07.children().add(n09);
        graphOfPeople.add(n07);

        n08.children().add(n06);
        n08.children().add(n05);
        n08.children().add(n07);
        n08.children().add(n09);
        n08.children().add(n10);
        graphOfPeople.add(n08);

        n09.children().add(n07);
        n09.children().add(n08);
        n09.children().add(n10);
        n09.children().add(n12);
        n09.children().add(n11);
        graphOfPeople.add(n09);

        n10.children().add(n08);
        n10.children().add(n07);
        n10.children().add(n09);
        n10.children().add(n11);
        n10.children().add(n12);
        graphOfPeople.add(n10);

        n11.children().add(n09);
        n11.children().add(n10);
        n11.children().add(n12);
        graphOfPeople.add(n11);

        n12.children().add(n10);
        n12.children().add(n09);
        n12.children().add(n11);
        graphOfPeople.add(n12);

        //randomize graph elements         
        Random rand = new Random();
        for (int j = 0; j < 1000; j++) {
            int index = rand.nextInt(graphOfPeople.size());
            Node gElement = graphOfPeople.remove(index);
            graphOfPeople.add(gElement);
        }

        return graphOfPeople;
    }

    /*
     * This is a recursive function to be used by cyclic test of graph
     */
    private boolean recurseCyclic(String name, Set<Node> children) {
        boolean result = false;
        for (Node child : children) {
            if (name.equals(child.name())) {
                result = true;
            }
        }
        if (!result) {
            for (Node child : children) {
                result = this.recurseCyclic(name, child.children());
                if (result) {
                    break;
                }
            }
        }
        return result;
    }

    //======================PRIVATE METHODS=================================//
    /*
     * This will create a graph of nodes as shown below.
     * Number are used to represent people for readability.
     *      7
     *    / | \
     *   /  |  \
     *  1   3   5
     *  |\ /|\ /|
     *  | X | X |
     *  |/_\|/_\|
     *  2   4   6
     */
    private List<Node> createGraphOfPeople02() {

        List<Node> graphOfPeople = new LinkedList<Node>();

        Node n01 = new NodeImpl("NODE01", MAX_DEPTH);
        Node n02 = new NodeImpl("NODE02", MAX_DEPTH);
        Node n03 = new NodeImpl("NODE03", MAX_DEPTH);
        Node n04 = new NodeImpl("NODE04", MAX_DEPTH);
        Node n05 = new NodeImpl("NODE05", MAX_DEPTH);
        Node n06 = new NodeImpl("NODE06", MAX_DEPTH);
        Node n07 = new NodeImpl("NODE07", MAX_DEPTH);

        n01.children().add(n02);
        n01.children().add(n03);
        n01.children().add(n04);
        graphOfPeople.add(n01);

        n02.children().add(n01);
        n02.children().add(n03);
        n02.children().add(n04);
        graphOfPeople.add(n02);

        n03.children().add(n01);
        n03.children().add(n02);
        n03.children().add(n04);
        n03.children().add(n06);
        n03.children().add(n05);
        graphOfPeople.add(n03);

        n04.children().add(n02);
        n04.children().add(n01);
        n04.children().add(n03);
        n04.children().add(n05);
        n04.children().add(n06);
        graphOfPeople.add(n04);

        n05.children().add(n03);
        n05.children().add(n04);
        n05.children().add(n06);
        n05.children().add(n07);
        graphOfPeople.add(n05);

        n06.children().add(n04);
        n06.children().add(n03);
        n06.children().add(n05);
        n06.children().add(n07);
        graphOfPeople.add(n06);

        n07.children().add(n05);
        n07.children().add(n06);
        graphOfPeople.add(n07);


        //randomize graph elements         
        Random rand = new Random();
        for (int j = 0; j < 1000; j++) {
            int index = rand.nextInt(graphOfPeople.size());
            Node gElement = graphOfPeople.remove(index);
            graphOfPeople.add(gElement);
        }

        return graphOfPeople;
    }

}
