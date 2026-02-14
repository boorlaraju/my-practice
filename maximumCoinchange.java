

public class maximumCoinchange 
{

    public static int max_coinChange(int coin[],int n,int s)
    {
        if(s==0)
        {
            return 1;
        }
        if(n==0)
        {
            return 0;
        }
        if(coin[n-1]<=s)
        {
            return (max_coinChange(coin, n, s-coin[n-1])+max_coinChange(coin, n-1, s));
        }
       
          return  max_coinChange(coin, n-1, s);   
        
    }

    public static int MaxCoinMem(int coin[],int n,int s,int dp[][])
    {
        if(dp[n][s]!=-1)
        {
            return dp[n][s];
        }
        if(s==0)
        {
            return dp[n][s]=1;
        }
        if(n==0)
        {
            return dp[n][s]=0;
        }
        if(coin[n-1]<=s)
        {
            return dp[n][s]=(MaxCoinMem(coin, n, s-coin[n-1],dp)+MaxCoinMem(coin, n-1, s,dp));
        }
       
          return  dp[n][s]=MaxCoinMem(coin, n-1, s,dp);   
        
    }
    public static int maxCoinTab(int n,int s,int coin[],int a[][])
    {
            for(int i=0;i<=n;i++)
            {
                for(int j=0;j<=s;j++)
                {
                    if(j==0)
                    {
                        a[i][j]=1;
                        continue;
                    }
                    if(i==0)
                    {
                        a[i][j]=0;
                        continue;
                    }
                    if(coin[i-1]<=j)
                    {
                        a[i][j]=a[i][j-coin[i-1]] +a[i-1][j];
                    }
                    else
                    {
                        a[i][j]=a[i-1][j];
                    }
                }
            }
            return a[n][s];
    }



    public static void main(String args[])
    {
        int coin[]={5,3,2,1,4};
        int n=coin.length;
        int s=8;
        int[][] dp=new int[n+1][s+1];
        for(int i=0;i<=n;i++)
        {
            for(int j=0;j<=s;j++)
            {
                dp[i][j]=-1;
            }
        }
        int[][] a= new int[n+1][s+1];
        System.out.println(max_coinChange(coin, n, s));
        System.out.println(MaxCoinMem(coin, n, s, dp));
        System.out.println(maxCoinTab(n, s, coin, a));

    }
}
