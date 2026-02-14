public class dijkstra
{
    boolean visited[];
    int dist[];
    int n;
    public dijkstra(int n)
    {
        visited = new boolean[n];
        dist = new int[n];
        this.n=n;

    }

    void dijkstra_algo(int src,int[][] adj)
    {
        for(int i=0;i<n;i++)
        {
            dist[i]=Integer.MAX_VALUE;
            visited[i]=false;
        }
        
        dist[src]=0;
        for(int i=0;i<n-1;i++)
        {
            int u=minDistNode();
            visited[u]=true;

            for(int v=0;v<n;v++)
            {
                if(!visited[v] && adj[u][v]!=0 && dist[u]!=Integer.MAX_VALUE &&
                dist[u]+adj[u][v] <dist[v]  )
                {
                    dist[v]=dist[u]+adj[u][v];
                }
            }
        }
    }

    int minDistNode()
    {
        int min_dis=Integer.MAX_VALUE;
        int min_node=-1;
        for(int i=0;i<n;i++)
        {
            if(!visited[i] && min_dis>dist[i])
            {
                min_dis=dist[i];
                min_node=i;
            }
        }
        return min_node;

    }

    public static void main(String args[])
    {
        int n=5;
        dijkstra d= new dijkstra(n);
        //int adj[][] = new int[n][n];
     
        int source = 0;

         int adj[][] = {
            { 0, 9, 6, 5, 3 },
            { 0, 0, 0, 0, 0 },
            { 0, 2, 0, 4, 0 },
            { 0, 0, 0, 0, 0 },
            { 0, 0, 0, 0, 0 }
        };

        d.dijkstra_algo(0, adj);
        for(int i=0;i<n;i++)
        {
            System.out.println(d.dist[i]);
            
        }
    }
}