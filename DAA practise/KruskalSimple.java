import java.util.Arrays;

public class KruskalSimple {
    static final int V = 4; // Number of vertices

    // Function to find the root of a node
    static int find(int[] parent, int i) {
        while (parent[i] != i)
            i = parent[i];
        return i;
    }

    // Function to perform the union of two sets
    static void union(int[] parent, int x, int y) {
        int xRoot = find(parent, x);
        int yRoot = find(parent, y);
        parent[yRoot] = xRoot;
    }

    // Function to implement Kruskal's algorithm
    static void kruskalMST(int[][] graph) {
        int[] parent = new int[V];
        for (int i = 0; i < V; i++)
            parent[i] = i;

        int[][] edges = new int[V * V][3];
        int edgeIndex = 0;
        for (int i = 0; i < V; i++) {
            for (int j = i + 1; j < V; j++) {
                if (graph[i][j] != 0) {
                    edges[edgeIndex][0] = i;
                    edges[edgeIndex][1] = j;
                    edges[edgeIndex][2] = graph[i][j];
                    edgeIndex++;
                }
            }
        }

        Arrays.sort(edges, 0, edgeIndex, (a, b) -> a[2] - b[2]);

        System.out.println("Edges in the Minimum Spanning Tree:");
        int minCost = 0;

        for (int i = 0; i < edgeIndex; i++) {
            int src = edges[i][0];
            int dest = edges[i][1];
            int weight = edges[i][2];

            int x = find(parent, src);
            int y = find(parent, dest);

            if (x != y) {
                System.out.println(src + " - " + dest + ": " + weight);
                union(parent, x, y);
                minCost += weight;
            }
        }

        System.out.println("\nMinimum cost = " + minCost);
    }

    public static void main(String[] args) {
        int[][] graph = {
                {0, 10, 6, 5},
                {10, 0, 0, 15},
                {6, 0, 0, 4},
                {5, 15, 4, 0}
        };

        kruskalMST(graph);
    }
}
