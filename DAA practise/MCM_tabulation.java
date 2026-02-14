import java.util.*;
public class MCM_tabulation {


    public static int MCM(int[] a,int n,int dp[][])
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
                    int val=dp[i][k]+dp[k+1][j]+ a[i-1]*a[k]*a[j];
                    if(val<min)
                    {
                        min=val;
                    }
                }
                dp[i][j]=min;
            }
        }
        return dp[1][n-1];
    }

    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter size of matrix");
        int n=sc.nextInt();
        int dp[][]= new int[n+1][n+1];
        int a[]=new int[n+1];
        for(int i=0;i<n;i++)
        {
            a[i]=sc.nextInt();
        }
        int ans=MCM(a, n, dp);
        System.out.println(ans);

        sc.close();
    }
    
}
