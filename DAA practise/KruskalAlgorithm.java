public class KruskalAlgorithm {
    int parent[];
    int n;
    int u,v;
    int mst=0;
    int[][] adj;
    KruskalAlgorithm(int n,int[][] adj)
    {
        this.n=n;
       // adj[][]= new int[n][n];
        parent=new int[n];
        for(int i=0;i<n;i++)
        {
            parent[i]=i;
        }
        this.adj=adj;
    }
    int findParent(int u)
    {
        if(parent[u]==u)
        {
            return u;
        }else
        {
            return findParent(parent[u]);
        }
    }

    void findMin(int n)
    {
        int min=Integer.MAX_VALUE;
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<n;j++)
            {
                if(adj[i][j]<min && adj[i][j]!=0)
                {
                    min=adj[i][j];
                    u=i;
                    v=j;
                }
            }
        }
    }
    void kruskal(int n)
    {
        int k=n-1;
        while(k!=0)
        {
            findMin(n);
            int pu=findParent(u);
            int pv=findParent(v);
            if(pu!=pv)
            {
                mst=mst+adj[u][v];
                parent[pv]=pu;
                k--;
            }
            adj[v][u]=0;
            adj[u][v]=0;
        }
    }

    public static void main(String[] args) {
        int adj[][]={
            {0,3,0,0,0,4},
            {3,0,2,0,1,2},
            {0,2,0,5,0,3},
            {0,0,5,0,4,0},
            {0,1,0,4,0,2},
            {4,2,3,0,2,0}
        };
        int n=6;
        KruskalAlgorithm k = new KruskalAlgorithm(n, adj);
        k.kruskal(n);
        System.out.println(k.mst);
    }
    
}
