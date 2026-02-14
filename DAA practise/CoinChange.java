import java.util.*;
public class CoinChange {
    int a[];
    int n;
    int s;
    int[][] dp;
    CoinChange(int n,int s)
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
    int MaxCoins(int n,int s)
    {
        if(n==0)
        {
            return 0;
        }
        if(s==0)
        {
            return 1;
        }
        if(s>=a[n-1])
        {
            return MaxCoins(n, s-a[n-1]) + MaxCoins(n-1, s);
        }else
        {
            return MaxCoins(n-1, s);
        }
    }

    int MaxCoins_tab()
    {
        for(int i=0;i<=n;i++)
        {
            for(int j=0;j<=s;j++)
            {
                if(j==0)
                {
                    dp[i][j]=1;
                    continue;
                }
                if(i==0)
                {
                    dp[i][j]=0;
                    continue;
                }
                if(a[i-1]<=j)
                {
                    dp[i][j]=dp[i][j-a[i-1]] + dp[i-1][j];
                }
                else{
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
        CoinChange c= new CoinChange(n,s);
        c.read();
        System.out.println(c.MaxCoins(n, s));
        System.out.println(c.MaxCoins_tab());
        sc.close();
    }
    
}
