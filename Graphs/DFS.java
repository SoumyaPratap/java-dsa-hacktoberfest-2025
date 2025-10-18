import java.util.*;

public class GraphDFS {
    private Map<Integer, List<Integer>> adjList = new HashMap<>();

    // Add edge (for undirected graph)
    public void addEdge(int u, int v) {
        adjList.putIfAbsent(u, new ArrayList<>());
        adjList.putIfAbsent(v, new ArrayList<>());
        adjList.get(u).add(v);
        adjList.get(v).add(u);
    }

    // DFS function
    public void dfs(int start, Set<Integer> visited) {
        visited.add(start);
        System.out.print(start + " ");

        for (int neighbor : adjList.get(start)) {
            if (!visited.contains(neighbor)) {
                dfs(neighbor, visited);
            }
        }
    }

    public static void main(String[] args) {
        GraphDFS graph = new GraphDFS();

        // Adding edges
        graph.addEdge(0, 1);
        graph.addEdge(0, 2);
        graph.addEdge(1, 3);
        graph.addEdge(2, 4);
        graph.addEdge(3, 5);

        System.out.println("Depth First Search starting from node 0:");
        graph.dfs(0, new HashSet<>());
    }
}
