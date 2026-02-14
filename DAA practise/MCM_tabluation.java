public class MCM_tabluation {

    int MCM_tab(int a[],int n,int dp[][])
    {
        for(int l=0;l<n;l++)
        {
            for(int i=1;i<=n-l;i++)
            {
                int j=i+l;
                if(i==j)
                {
                    dp[i][j]=0;
                    continue;
                }
                int min=Integer.MAX_VALUE;
                for(int k=i;k<j;k++)
                {
                    int val=dp[i][k]+ dp[k+1][j] + a[i-1]*a[k]*a[j];
                    if(min > val)
                    {
                        min=val;
                    }
                }
                dp[i][j]=min;
            }
        }
        return dp[1][n-1];
    }


    public static void main(String args[])
    {
        int a[]={1,2,3,4,5,6};
        int n=a.length;
        MCM_tabluation t= new MCM_tabluation();
        int[][] dp = new int[n][n]; 
        int res=t.MCM_tab(a, a.length-1,dp);
        System.out.println(res);

        
    }
    
}
