/*
Question:
Write a Program to check the connectivity of a graph using BFS.
*/

import java.util.*;

public class GraphConnectivityUsingBFS {

    private int vertices;
    private LinkedList<Integer>[] adjList;

    GraphConnectivityUsingBFS(int vertices) {

        this.vertices = vertices;

        adjList = new LinkedList[vertices];

        for (int i = 0; i < vertices; i++) {
            adjList[i] = new LinkedList<>();
        }
    }

    void addEdge(int source, int destination) {

        adjList[source].add(destination);
        adjList[destination].add(source);
    }

    boolean isConnected() {

        boolean visited[] = new boolean[vertices];

        Queue<Integer> queue = new LinkedList<>();

        queue.add(0);
        visited[0] = true;

        while (!queue.isEmpty()) {

            int node = queue.poll();

            for (int neighbor : adjList[node]) {

                if (!visited[neighbor]) {

                    visited[neighbor] = true;
                    queue.add(neighbor);
                }
            }
        }

        for (boolean v : visited) {

            if (!v)
                return false;
        }

        return true;
    }

    public static void main(String[] args) {

        GraphConnectivityUsingBFS g = new GraphConnectivityUsingBFS(5);

        g.addEdge(0, 1);
        g.addEdge(1, 2);
        g.addEdge(2, 3);
        g.addEdge(3, 4);

        if (g.isConnected())
            System.out.println("Graph is Connected");

        else
            System.out.println("Graph is Not Connected");
    }
}
