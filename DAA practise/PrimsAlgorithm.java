public class PrimsAlgorithm {

    boolean visited[];
    int parent[];
    int n;
    int mst=0;
    PrimsAlgorithm(int n)
    {
        visited = new boolean[n];
        parent = new int[n];
        this.n=n ;

    }

    void prims(int adj[][])
    {
        int k=n-1;
        visited[0]=true;
        while(k>0)
        {
            int p=0;
            int c=0;
            int min=Integer.MAX_VALUE;
            for(int i=0;i<n;i++)
            {
                if(visited[i])
                {
                    for(int j=0;j<n;j++)
                    {
                        if(adj[i][j]<min && adj[i][j]!=0 && !visited[j])
                        {
                            p=i;
                            c=j;
                            min=adj[i][j];
                        }
                    }
                }
            }
            visited[c]=true;
            parent[c]=p;
            adj[p][c]=0;
            adj[c][p]=0;
            mst=mst+min;
            System.out.println(p +" -> "+c);
            k--;


        }
    }


    public static void main(String rags[])
    {
        int adj[][]={
            {0,3,0,0,0,4},
            {3,0,2,0,1,2},
            {0,2,0,5,0,3},
            {0,0,5,0,4,0},
            {0,1,0,4,0,2},
            {4,2,3,0,2,0}
        };
        PrimsAlgorithm p= new PrimsAlgorithm(6);
        p.prims(adj);
        System.out.println(p.mst);
    }
    
}
