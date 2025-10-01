package Graphs;

import java.util.*;

public class DFS {

    // Depth-First Search traversal
    public static void dfs(int n, List<List<Integer>> adj, int start, boolean[] visited) {
        visited[start] = true;            // Mark the current node as visited
        System.out.print(start + " ");    // Print the node

        // Visit all neighbors recursively
        for (int v : adj.get(start)) {
            if (!visited[v]) {
                dfs(n, adj, v, visited);
            }
        }
    }

    public static void main(String[] args) {
        int n = 6; // Number of vertices

        // Initialize adjacency list
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());

        // Add edges (undirected graph example)
        adj.get(0).add(1);
        adj.get(0).add(2);
        adj.get(1).add(0);
        adj.get(1).add(3);
        adj.get(1).add(4);
        adj.get(2).add(0);
        adj.get(2).add(5);
        adj.get(3).add(1);
        adj.get(4).add(1);
        adj.get(5).add(2);

        boolean[] visited = new boolean[n]; // Track visited nodes

        System.out.print("DFS Traversal starting from node 0: ");
        dfs(n, adj, 0, visited); // Start DFS from node 0
        System.out.println();
    }
}

