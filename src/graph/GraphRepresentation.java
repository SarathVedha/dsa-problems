package graph;

import java.util.*;

public class GraphRepresentation {

    // Undirected Graph Adjacency List
    public static void unDirectedGraphAdjList() {

        // from 1 to 5, undirected means both sides connected
        int vertices = 5;
        int[][] edges = {
                {1, 2}, // 1 connected to 2 and 2 connected to 1
                {1, 4},
                {2, 3},
                {2, 4},
                {3, 5},
                {4, 5},
                {5, 3}
        };

        Map<Integer, List<Integer>> adjList = new HashMap<>();
        for (int i = 1; i <= vertices; i++) {
            adjList.put(i, new ArrayList<>());
        }

        for (int[] edge : edges) {

            // both sides connecting because its undirected graph
            adjList.get(edge[0]).add(edge[1]);
            adjList.get(edge[1]).add(edge[0]);
        }

        System.out.println("Undirected Graph Adjacency List");
        adjList.forEach((key, value) -> System.out.println(key + " - " + value));
    }

    // Directed Graph Adjacency List
    public static void directedGraphAdjList() {

        // from 1 to 5, directed means connected with arrow directions
        int vertices = 5;
        int[][] edges = {
                {1, 2}, // 1 connected to 2 only
                {1, 4}, // 1 connected to 4 only
                {2, 3},
                {2, 4},
                {3, 5},
                {4, 5},
                {5, 3}
        };

        Map<Integer, List<Integer>> adjList = new HashMap<>();
        for (int i = 1; i <= vertices; i++) {
            adjList.put(i, new ArrayList<>());
        }

        for (int[] edge : edges) {

            // connected with one direction
            adjList.get(edge[0]).add(edge[1]);
        }

        System.out.println("Directed Graph Adjacency List");
        adjList.forEach((key, value) -> System.out.println(key + " - " + value));
    }

    public static void directedGraphAdjMatrix() {

        int vertices = 5 ;
        int[][] edges = {
                {1, 2}, // 1 connected to 2 only
                {1, 4}, // 1 connected to 4 only
                {2, 3},
                {2, 4},
                {3, 5},
                {4, 5},
                {5, 3}
        };

        // Skipping 0 row and column
        int[][] matrix = new int[vertices + 1][vertices + 1];
        for (int[] edge : edges) {

            matrix[edge[0]][edge[1]] = 1;
        }

        System.out.println("Directed Graph Adjacency Matrix");
        printMatrix(matrix);
    }

    private static void printMatrix(int[][] matrix) {

        // Skipping 0 row and column
        for (int row = 1; row < matrix.length; row++) {

            for (int col = 1; col < matrix[row].length; col++) {

                System.out.print(matrix[row][col] + " ");
            }
            System.out.println();
        }
    }

    public static void unDirectedGraphAdjMatrix() {

        int vertices = 5 ;
        int[][] edges = {
                {1, 2}, // 1 connected to 2 only
                {1, 4}, // 1 connected to 4 only
                {2, 3},
                {2, 4},
                {3, 5},
                {4, 5},
                {5, 3}
        };

        // Skipping 0 row and column
        int[][] matrix = new int[vertices + 1][vertices + 1];
        for (int[] edge : edges) {
            matrix[edge[0]][edge[1]] = 1;
            matrix[edge[1]][edge[0]] = 1;
        }

        System.out.println("UnDirected Graph Adjacency Matrix");
        printMatrix(matrix);
    }

    public static void main(String[] args) {

        unDirectedGraphAdjList();
        directedGraphAdjList();
        unDirectedGraphAdjMatrix();
        directedGraphAdjMatrix();
    }
}
