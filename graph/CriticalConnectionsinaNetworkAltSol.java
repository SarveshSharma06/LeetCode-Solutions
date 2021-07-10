package graph;

import java.util.*;

/**
 * @author sarvo on 3/6/21.
 * <p>
 * https://leetcode.com/problems/critical-connections-in-a-network/discuss/1059067/Java-Solution-With-Detailed-Explanation-and-Comments
 * <p>
 * Time Complexity: O(V + E)O(V+E) where VV represents the number of vertices and EE represents the number of edges in the graph.
 */
public class CriticalConnectionsinaNetworkAltSol {

    public static void main(String[] args) {
        List<List<Integer>> connections = new ArrayList<>();
        connections.add(0, Arrays.asList(0, 1));
        connections.add(1, Arrays.asList(1, 2));
        connections.add(2, Arrays.asList(2, 0));
        connections.add(3, Arrays.asList(1, 3));

        System.out.println(criticalConnections(4, connections).toString());
    }

    // We define some variables here, so we don't have to bother passing them between recursions

    // We need a graph to store each node and store the connection info between each node
    // As all nodes are marked from 0 ~ n-1, we can use array to store each node,
    // and a list to store the connection info
    static List<Integer>[] graph;
    // We need a visited map to record if we visite a node already
    static boolean[] visited;
    // We need a timestamp map to record timer info of each node
    static int[] rank;
    // We need a global integer to represent the timer
    static int currRankVal;
    // We need a variable to store the ans
    static List<List<Integer>> result;

    public static List<List<Integer>> criticalConnections(int n, List<List<Integer>> connections) {
        // Start building the graph
        graph = new ArrayList[n];
        for (int i = 0; i < n; i++) {
            graph[i] = new ArrayList<>();
        }

        for (List<Integer> conn : connections) {
            graph[conn.get(0)].add(conn.get(1));
            graph[conn.get(1)].add(conn.get(0));
        }

        // Initialize those global variables
        visited = new boolean[n];
        rank = new int[n];
        currRankVal = 0;
        result = new ArrayList<>();

        // Start the dfs from node 0, and no prev node so far
        dfs(-1, 0);

        // As this is a connected graph, dfs will make sure we visited each node and collect all critical connections
        return result;
    }

    public static void dfs(int prev, int curr) {
        // Mark the curr node as visited
        visited[curr] = true;

        // Record the current rank for this node
        rank[curr] = currRankVal;

        // Use a local variable to store the current rank as the actual rank for the later comparison usage
        // Because each node's rank might be updated later during the dfs
        int currRank = currRankVal;

        // After recording, increase the rank value as we will move to next node later
        currRankVal++;

        // Start dfs each connected node of the current node
        for (int neighbor : graph[curr]) {

            // Skip if the connected node is the previous node.
            if (neighbor == prev) {
                continue;
            }

            // Dfs this node if we haven't visited it yet
            if (!visited[neighbor]) {
                dfs(curr, neighbor);
            }

            // If after doing the dfs call or not doing it, we find the neighbor node has a lower timer.
            // We could tell the neighbor node might be a previous visited node or it's a node in the circle that has been updated
            // to the lowest timer in that circle.
            // In neighbor words, the current node is in that circle as well. So we update the current node to the lowest timer in
            // that circle.

            rank[curr] = Math.min(rank[curr], rank[neighbor]);

            // If we are not in a circle, the previous line won't take effect. That means
            // the neighbor node's timer is higher than the current one.
            // Which must be higher than, because we visited the neighbor node later than the current one
            // It proves the neighbor node might be in another circle or just by itself.
            // So we can say the edge between current node and the neighbor node is critical connection
            if (currRank < rank[neighbor]) {
                result.add(Arrays.asList(curr, neighbor));
            }
        }
    }
}
