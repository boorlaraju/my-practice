import java.util.Scanner;

public class MinCoinChange {

    int a[];
    int n;
    int s;
    int[][] dp;
    MinCoinChange(int n,int s)
    {
        this.n=n;
        this.s=s;
        a=new int[n];
        dp=new int[n+1][s+1];
        

    }
     void read()
    {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter array of coins");
        for(int i=0;i<n;i++)
        {
            a[i]=sc.nextInt();
        }
        
        sc.close();
    }
    int MinCoins(int n,int s)
    {
        if(s==0)
        {
            return 0;
        }
        if(n==0)
        {
            return Integer.MAX_VALUE-1;
        }
        if(a[n-1]<=s)
        {
            return Math.min( 1+MinCoins(n, s-a[n-1]), MinCoins(n-1, s));
        }
        else{
            return MinCoins(n-1, s);
        }
    }
     
    int MinCoins_tab()
    {
        for(int i=0;i<=n;i++)
        {
            for(int j=0;j<=s;j++)
            {
                if(j==0)
                {
                    dp[i][j]=0;
                    continue;
                }
                if(i==0)
                {
                    dp[i][j]=Integer.MAX_VALUE-1;
                    continue;
                }
                if(a[i-1]<=j)
                {
                    dp[i][j]=Math.min(1+dp[i][j-a[i-1]],dp[i-1][j]);
                }
                else
                {
                    dp[i][j]=dp[i-1][j];
                }
            }
        }
        return dp[n][s];
    }

    public static void main(String args[])
    {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter no coins");
        int n=sc.nextInt();
        System.out.println("enter sum");
        int s=sc.nextInt();
        MinCoinChange c= new MinCoinChange(n,s);
        c.read();
        System.out.println(c.MinCoins(n, s));
        System.out.println(c.MinCoins_tab());
        sc.close();
    }
    
}
