/*
Question:
Write a Program to implement BFS Algorithm and print
the BFS sequence starting with node A.
*/

import java.util.*;

public class BFSGraphTraversal {

    private Map<String, List<String>> graph = new HashMap<>();

    // Add edge
    void addEdge(String source, String destination) {
        graph.computeIfAbsent(source, k -> new ArrayList<>()).add(destination);
    }

    // BFS Traversal
    void bfs(String start) {

        Queue<String> queue = new LinkedList<>();
        Set<String> visited = new HashSet<>();

        queue.add(start);
        visited.add(start);

        while (!queue.isEmpty()) {

            String node = queue.poll();

            System.out.print(node + " ");

            for (String neighbor : graph.getOrDefault(node, new ArrayList<>())) {

                if (!visited.contains(neighbor)) {

                    visited.add(neighbor);
                    queue.add(neighbor);
                }
            }
        }
    }

    public static void main(String[] args) {

        BFSGraphTraversal g = new BFSGraphTraversal();

        // Graph from image
        g.addEdge("A", "B");
        g.addEdge("B", "D");
        g.addEdge("D", "C");
        g.addEdge("D", "E");
        g.addEdge("D", "F");
        g.addEdge("E", "G");
        g.addEdge("G", "H");

        System.out.println("BFS Traversal starting from A:");

        g.bfs("A");
    }
}
