package leetcode.helper;

import java.util.LinkedList;

/**
 * @author sarvo on 3/23/19.
 */
public class Graph<T> {

    private int numOfVertices;

    private LinkedList<Integer> adj[];

    public Graph(int numOfVertices) {
        this.numOfVertices = numOfVertices;
        this.adj = new LinkedList[numOfVertices];
        for (int i = 0; i < numOfVertices; ++i)
            this.adj[i] = new LinkedList();
    }

    public void addEdge(int v, int w) {
        this.adj[v].add(w);  // Add w to v's list.
    }

    public int getNumOfVertices() {
        return this.numOfVertices;
    }

    public LinkedList<Integer> getAdjList(int vertex) {
        return this.adj[vertex];
    }

    public LinkedList<Integer>[] getGraphList() {
        return this.adj;
    }
}
