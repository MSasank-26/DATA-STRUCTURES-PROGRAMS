/*
Question:
Write a Program to implement DFS algorithm and print
the DFS sequence for the graph starting with node D.
*/

import java.util.*;

public class DFSGraphTraversal {

    private Map<String, List<String>> graph = new HashMap<>();

    // Add edge
    void addEdge(String source, String destination) {
        graph.computeIfAbsent(source, k -> new ArrayList<>()).add(destination);
    }

    // DFS Traversal
    void dfs(String node, Set<String> visited) {

        visited.add(node);

        System.out.print(node + " ");

        for (String neighbor : graph.getOrDefault(node, new ArrayList<>())) {

            if (!visited.contains(neighbor)) {
                dfs(neighbor, visited);
            }
        }
    }

    public static void main(String[] args) {

        DFSGraphTraversal g = new DFSGraphTraversal();

        // Graph from image
        g.addEdge("D", "C");
        g.addEdge("D", "E");
        g.addEdge("D", "F");
        g.addEdge("E", "G");
        g.addEdge("G", "H");
        g.addEdge("H", "B");
        g.addEdge("A", "B");
        g.addEdge("F", "C");

        System.out.println("DFS Traversal starting from D:");

        g.dfs("D", new HashSet<>());
    }
}
