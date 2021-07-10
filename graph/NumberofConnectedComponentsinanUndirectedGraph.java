package graph;

import java.util.*;

/**
 * @author sarvo on 3/7/21.
 */
public class NumberofConnectedComponentsinanUndirectedGraph {

    public int countComponents(int n, int[][] edges) {

        if ( edges == null || edges.length == 0) {
            return n;
        }

        Map<Integer, Set<Integer>> graph = buildGraph(edges, n);

        int count = 0;
        Queue<Integer> queue = new LinkedList<>();
        Set<Integer> visited = new HashSet<> ();

        for (Integer vertex : graph.keySet()) {

            if (!visited.contains(vertex)) {
                queue.add(vertex);
                visited.add(vertex);
                count++;

                while (!queue.isEmpty()) {
                    Integer node = queue.poll();

                    for (Integer neigh : graph.get(node)) {
                        if (!visited.contains(neigh)) {
                            visited.add(neigh);
                            queue.add(neigh);
                        }
                    }
                }
            }

        }

        return count;
    }

    public Map<Integer, Set<Integer>> buildGraph(int[][] edges, int n) {

        Map<Integer, Set<Integer>> graph = new HashMap<>();
        for (int i = 0; i < n; i++) {
            graph.put(i, new HashSet<>());
        }

        for (int[] edge : edges) {
            graph.get(edge[0]).add(edge[1]);
            graph.get(edge[1]).add(edge[0]);
        }

        return graph;
    }
}
