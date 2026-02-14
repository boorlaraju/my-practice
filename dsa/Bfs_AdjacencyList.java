package dsa;
import java.util.*;

public class Bfs_AdjacencyList {


    private static ArrayList<Integer> BFS (int V,ArrayList<ArrayList<Integer>> adj)
    {
        int[] visited = new int[V+1];
        ArrayList<Integer> bfs = new ArrayList<>();
        Queue<Integer> queue = new LinkedList<Integer>(); 
        queue.add(1);
        visited[1]=1;

        while(! queue.isEmpty())
        {
            int node = queue.remove();
            bfs.add(node);

            for(int i : adj.get(node))
            {
                if(visited[i]!=1)
                {
                    queue.add(i);
                    visited[i]=1;
                }
            }

        }
        return bfs;

    }

    public static void main(String args[])
    {
        Scanner sc= new Scanner(System.in);
        ArrayList<ArrayList<Integer>> adj =new ArrayList<>();
        System.out.println("enter number of vertices");
        int n=sc.nextInt();
        for(int i=0;i<=n;i++)
        {
            adj.add(new ArrayList<>());
        }
        System.out.println("Enter number of edges");
        int E=sc.nextInt();
        for(int i=0;i<E;i++)
        {
            int u,v;
            u=sc.nextInt();
            v=sc.nextInt();
            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        for(int i=0;i<=n;i++)
        {
            System.out.println(i+"-->"+adj.get(i));
        }
        sc.close();
        ArrayList<Integer> bfs = new ArrayList<>();

        bfs=BFS(n,adj);

        System.out.println(bfs);
    }
    
}
