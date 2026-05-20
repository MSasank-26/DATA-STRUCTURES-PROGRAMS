/*
Question:
Write a Program to implement Kruskal’s Algorithm
and find the Minimum Spanning Tree.
*/

import java.util.*;

class Edge implements Comparable<Edge> {

    int source, destination, weight;

    public int compareTo(Edge compareEdge) {
        return this.weight - compareEdge.weight;
    }
}

class Subset {

    int parent, rank;
}

public class KruskalsAlgorithm {

    int vertices, edges;

    Edge edge[];

    KruskalsAlgorithm(int v, int e) {

        vertices = v;
        edges = e;

        edge = new Edge[e];

        for (int i = 0; i < e; i++) {
            edge[i] = new Edge();
        }
    }

    int find(Subset subsets[], int i) {

        if (subsets[i].parent != i)
            subsets[i].parent = find(subsets, subsets[i].parent);

        return subsets[i].parent;
    }

    void union(Subset subsets[], int x, int y) {

        int xroot = find(subsets, x);
        int yroot = find(subsets, y);

        if (subsets[xroot].rank < subsets[yroot].rank)
            subsets[xroot].parent = yroot;

        else if (subsets[xroot].rank > subsets[yroot].rank)
            subsets[yroot].parent = xroot;

        else {
            subsets[yroot].parent = xroot;
            subsets[xroot].rank++;
        }
    }

    void kruskalMST() {

        Edge result[] = new Edge[vertices];

        for (int i = 0; i < vertices; i++) {
            result[i] = new Edge();
        }

        Arrays.sort(edge);

        Subset subsets[] = new Subset[vertices];

        for (int i = 0; i < vertices; i++) {

            subsets[i] = new Subset();
            subsets[i].parent = i;
            subsets[i].rank = 0;
        }

        int e = 0;
        int i = 0;

        while (e < vertices - 1) {

            Edge nextEdge = edge[i++];

            int x = find(subsets, nextEdge.source);
            int y = find(subsets, nextEdge.destination);

            if (x != y) {

                result[e++] = nextEdge;
                union(subsets, x, y);
            }
        }

        System.out.println("Edges in MST:");

        for (i = 0; i < e; i++) {

            System.out.println(result[i].source + " -- " +
                    result[i].destination +
                    " == " + result[i].weight);
        }
    }

    public static void main(String[] args) {

        int V = 4;
        int E = 5;

        KruskalsAlgorithm graph =
                new KruskalsAlgorithm(V, E);

        graph.edge[0].source = 0;
        graph.edge[0].destination = 1;
        graph.edge[0].weight = 10;

        graph.edge[1].source = 0;
        graph.edge[1].destination = 2;
        graph.edge[1].weight = 6;

        graph.edge[2].source = 0;
        graph.edge[2].destination = 3;
        graph.edge[2].weight = 5;

        graph.edge[3].source = 1;
        graph.edge[3].destination = 3;
        graph.edge[3].weight = 15;

        graph.edge[4].source = 2;
        graph.edge[4].destination = 3;
        graph.edge[4].weight = 4;

        graph.kruskalMST();
    }
}
