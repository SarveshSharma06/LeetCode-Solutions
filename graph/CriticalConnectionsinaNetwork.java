package graph;

import javafx.util.Pair;

import java.util.*;

/**
 * @author sarvo on 3/6/21.
 *
 * https://leetcode.com/problems/critical-connections-in-a-network/solution/
 *
 * Time Complexity: O(V + E)O(V+E) where VV represents the number of vertices and EE represents the number of edges in the graph.
 */
public class CriticalConnectionsinaNetwork {

    private Map<Integer, List<Integer>> graph;
    private Map<Integer, Integer> rank;

    // stores connection between node, true is connection is present.
    private Map<Pair<Integer, Integer>, Boolean> connDict;

    public List<List<Integer>> criticalConnections(int n, List<List<Integer>> connections) {

        this.formGraph(n, connections);
        this.dfs(0, 0);

        List<List<Integer>> result = new ArrayList<>();
        for (Pair<Integer, Integer> criticalConnection : this.connDict.keySet()) {
            result.add(new ArrayList<Integer>(Arrays.asList(criticalConnection.getKey(), criticalConnection.getValue())));
        }

        return result;
    }

    private int dfs(int node, int discoveryRank) {

        // That means this node is already visited. We simply return the rank.
        if (this.rank.get(node) != null) {
            return this.rank.get(node);
        }

        // Update the rank of this node, rank for root/starting vertex is 0.
        this.rank.put(node, discoveryRank);

        // This is the max we have seen till now. So we start with this instead of INT_MAX or something.
        int minRank = discoveryRank + 1;

        for (Integer neighbor : this.graph.get(node)) {

            // Skip the parent.
            Integer neighRank = this.rank.get(neighbor);
            if (neighRank != null && neighRank == discoveryRank - 1) {
                continue;
            }

            // Recurse on the neighbor.
            int recursiveRank = this.dfs(neighbor, discoveryRank + 1);

            // Step 1, check if this edge needs to be discarded.
            if (recursiveRank <= discoveryRank) {
                // it means a cycle is detected and edge is not critical and can be removed.
                int sortedU = Math.min(node, neighbor);
                int sortedV = Math.max(node, neighbor);
                this.connDict.remove(new Pair<>(sortedU, sortedV));
            }

            // Step 2, update the minRank if needed.
            minRank = Math.min(minRank, recursiveRank);
        }

        return minRank;
    }

    /**
     * Create graph.
     * assigns initial rank as null for each node.
     * create connections dictionary
     *
     */
    private void formGraph(int n, List<List<Integer>> connections) {

        this.graph = new HashMap<>();
        this.rank = new HashMap<>();
        this.connDict = new HashMap<>();

        // Default rank for unvisited nodes is "null"
        for (int i = 0; i < n; i++) {
            this.graph.put(i, new ArrayList<>());
            this.rank.put(i, null);
        }

        for (List<Integer> edge : connections) {

            // Bidirectional edges
            int u = edge.get(0), v = edge.get(1);
            this.graph.get(u).add(v);
            this.graph.get(v).add(u);

            int sortedU = Math.min(u, v);
            int sortedV = Math.max(u, v);
            connDict.put(new Pair<>(sortedU, sortedV), true);
        }
    }
}
