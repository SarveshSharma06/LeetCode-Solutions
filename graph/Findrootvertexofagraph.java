package graph;

import helper.Graph;

import java.util.Arrays;
import java.util.List;

/**
 * @author sarvo on 2/28/21.
 */
public class Findrootvertexofagraph {

    public static int findRootVertex(Graph graph, int N) {

        boolean[] visited = new boolean[N];

        // to store root vertex.
        int rootVertex = -1;
        for (int i = 0; i < N; i++) {

            if (!visited[i]) {
                dfs(graph, i, visited);
                rootVertex = i;
            }
        }

        // now check if there is any other root vertex by starting with above fetched root vertex.
        visited = new boolean[N];
        dfs(graph, rootVertex, visited);

        for (boolean flag : visited) {
            if (!flag) {
                return -1;
            }
        }

        return rootVertex;
    }

    public static void dfs(Graph graph, int vertex, boolean[] visited) {
        visited[vertex] = true;

        List<Integer> adList = (List<Integer>) graph.getAdjList(vertex);
        for (int u : adList) {
            // `u` is not discovered
            if (!visited[u]) {
                dfs(graph, u, visited);
            }
        }
    }

    public static void main(String[] args) {
        // total number of nodes in the graph
        int N = 6;

        // build a directed graph from the given edges
        Graph graph = new Graph(N);
        graph.addEdge(0, 1);
        graph.addEdge(1, 2);
        graph.addEdge(2, 3);
        graph.addEdge(3, 0);
        graph.addEdge(4, 3);
        graph.addEdge(4, 5);
        graph.addEdge(5, 0);

        // find the root vertex in the graph
        int root = findRootVertex(graph, N);

        if (root != -1) {
            System.out.println("The root vertex is " + root);
        } else {
            System.out.println("The root vertex does not exist");
        }
    }
}
