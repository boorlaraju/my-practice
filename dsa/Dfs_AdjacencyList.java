package dsa;

import java.util.*;

public class Dfs_AdjacencyList {

    private static ArrayList<Integer> DFS(int V,ArrayList<ArrayList<Integer>> adj)
    {
        Stack<Integer> stack= new Stack<>();
        ArrayList<Integer> dfs = new ArrayList<>();
        int[] visited= new int[V+1];
        
        stack.push(1);
        while(!stack.isEmpty())
        {
            int node=stack.pop();
            if(visited[node]!=1)
            {
                stack.push(node);
                
                visited[node]=1;
        
            
                dfs.add(node);
                for(int i:adj.get(node))
                {
                    
                    stack.push(i);
                    
                }
            }
        }
        return dfs;

    }
    public static ArrayList<Integer> dfs_algo(int V,ArrayList<ArrayList<Integer>> adj)
    {
        Stack<Integer> stack= new Stack<>();
        ArrayList<Integer> dfs = new ArrayList<>();
        int[] visited= new int[V+1];

        stack.push(1);
        while(!stack.isEmpty())
        {
            int node=stack.pop();
           // if(visited[node]!=1)
            {

                visited[node]=1;
                dfs.add(node);
            }
            for(int i:adj.get(node))
            {
                if(visited[i]!=1)
                {

                    stack.push(i);
                }
                
            }
            
        }
        return dfs;
    }

    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Eneter number of edges");
        int n=sc.nextInt();
        ArrayList<ArrayList<Integer>> adj=new ArrayList<ArrayList<Integer>>();
        for(int i=0;i<=n;i++)
        {
            adj.add(new ArrayList<>());
        }
        for(int i=1;i<=n;i++)
        {
            adj.add(new ArrayList<>());
            int u,v;
            u=sc.nextInt();
            v=sc.nextInt();
            adj.get(u).add(v);
            adj.get(v).add(u);
            
        }
        for(int i=0;i<=n;i++)
        {
            System.out.println(i+"-->"+ adj.get(i));
        }
       ArrayList<Integer> dfs=new ArrayList<>();
        dfs=DFS(7,adj);
        System.out.println(dfs);
        ArrayList<Integer> dfs_algo=new ArrayList<>();
        dfs_algo=dfs_algo(7, adj);
        System.out.println(dfs_algo);

        sc.close();
    }
    
}
