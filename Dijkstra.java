import java.util.Arrays;

public class Dijkstra {
    private int[] distances;
    private boolean[] settled;
    private int n;
    private int[][] adjMatrix;

    public Dijkstra(int n) {
        this.n = n;
        distances = new int[n];
        settled = new boolean[n];
        adjMatrix = new int[n][n];
    }

    public void dijkstra(int[][] adjMatrix, int src) {
        this.adjMatrix = adjMatrix;

        Arrays.fill(distances, Integer.MAX_VALUE);
        distances[src] = 0;

        for (int i = 0; i < n - 1; i++) {
            int u = getMinimumDistanceNode();
            settled[u] = true;

            for (int v = 0; v < n; v++) {
                if (!settled[v] && adjMatrix[u][v] != 0 && distances[u] != Integer.MAX_VALUE && distances[u] + adjMatrix[u][v] < distances[v]) {
                    distances[v] = distances[u] + adjMatrix[u][v];
                }
            }
        }
    }

    private int getMinimumDistanceNode() {
        int minDistance = Integer.MAX_VALUE;
        int minDistanceNode = -1;

        for (int i = 0; i < n; i++) {
            if (!settled[i] && distances[i] < minDistance) {
                minDistance = distances[i];
                minDistanceNode = i;
            }
        }

        return minDistanceNode;
    }

    public static void main(String[] args) {
        int n = 5;
        int source = 0;

        int[][] adjMatrix = {
            { 0, 9, 6, 5, 3 },
            { 0, 0, 0, 0, 0 },
            { 0, 2, 0, 4, 0 },
            { 0, 0, 0, 0, 0 },
            { 0, 0, 0, 0, 0 }
        };

        Dijkstra dijkstra = new Dijkstra(n);
        dijkstra.dijkstra(adjMatrix, source);

        System.out.println("The shortest path from node :");
        for (int i = 0; i < dijkstra.distances.length; i++) {
            System.out.println(source + " to " + i + " is " + dijkstra.distances[i]);
        }
    }
}
