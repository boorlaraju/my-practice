import java.util.Scanner;

class knapsack
{
    int wt[];
    int val[];
    int n;
    int W;
    int[][] dp;
    knapsack(int n,int W)
    {
         this.n=n;
         this.W=W;
        wt=new int[n];
        val=new int[n];
        dp=new int[n+1][W+1];
    }
    void fill()
    {   Scanner sc=new Scanner(System.in);
        System.out.println("enter weights array");
        for(int i=0;i<n;i++)
        {
            wt[i]=sc.nextInt();
        }
        System.out.println("enter values array");
        for(int i=0;i<n;i++)
        {
            val[i]=sc.nextInt();
        }
        sc.close();


    }
    int ks(int n,int W)
    {
        if(n==0 || W==0)
        {
            return 0;
        }
        if(wt[n-1]<=W)
        {
            return Math.max( val[n-1]+ks(n-1,W-wt[n-1]) , ks(n-1,W) );
        }
        else
        {
            return ks(n-1,W);
        }
    }


    int ks_tab(int n,int W)
    {
        System.out.println(dp.length +" "+dp[0].length);
        
        for(int i=1;i<=n;i++)
        {
            for(int j=1;j<=W;j++)
            {
                if(i==0 || j==0)
                {
                    dp[i][j]=0;
                    continue;
                }
                
                if(wt[i-1]<=j)
                {
                    dp[i][j]=Math.max(val[i-1]+dp[i-1][j-wt[i-1]],dp[i-1][j]);

                }
                else
                {
                    dp[i][j]=dp[i-1][j];
                }
            }
        }
        return dp[n][W];
    }

    public static void main(String args[])
    {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter number of weights");
        int n=sc.nextInt();
        System.out.println("enter weight of bag ");
        int W=sc.nextInt();
        knapsack ks= new knapsack(n, W);
        ks.fill();
       int ans= ks.ks(n, W);
        System.out.println(ans);
        System.out.println(ks.ks_tab(n,W));
        sc.close();
        

    }
}