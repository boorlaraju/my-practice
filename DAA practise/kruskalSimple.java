import java.util.Scanner;

public class kruskalSimple {
    static int V; // Number of vertices
    static int[][] adj; // Adjacency matrix
    static int[] parent; // Parent array for union-find

    // Find function with path compression
    static int find(int i) {
        while (parent[i] != 0)
            i = parent[i];
        return i;
    }

    // Union function to merge two sets
    static boolean union(int i, int j) {
        if (i != j) {
            parent[j] = i;
            return true;
        }
        return false;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of vertices: ");
        V = scanner.nextInt();

        adj = new int[V + 1][V + 1];
        parent = new int[V + 1];

        System.out.println("Enter the cost adjacency matrix:");
        for (int i = 1; i <= V; i++) {
            for (int j = 1; j <= V; j++) {
                adj[i][j] = scanner.nextInt();
                if (adj[i][j] == 0)
                    adj[i][j] = 999; // Representing no edge with a large number
            }
        }

        int ne = 1; // Number of edges included in MST
        int mincost = 0;

        System.out.println("The edges of the minimum cost spanning tree are:");
        while (ne < V) {
            int min = 999, a = -1, b = -1;
            for (int i = 1; i <= V; i++) {
                for (int j = 1; j <= V; j++) {
                    if (adj[i][j] < min) {
                        min = adj[i][j];
                        a = i;
                        b = j;
                    }
                }
            }

            int u = find(a);
            int v = find(b);

            if (union(u, v)) {
                System.out.printf("%d edge (%d,%d) = %d\n", ne++, a, b, min);
                mincost += min;
            }
            adj[a][b] = adj[b][a] = 999;
        }

        System.out.println("\nMinimum cost = " + mincost);
    }
}
