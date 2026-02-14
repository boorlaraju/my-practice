import java.util.*;
class subsetsum
{
    public static boolean subset(int ind,int s,int wt[])
    {
        if(s==0)
        {
            return true;
        }
        if(ind==0)
        {
            return false;
        }
        if(wt[ind-1]<=s)
        {
            return subset(ind-1,s-wt[ind-1],wt) || subset(ind-1,s,wt);
        }
        else
        {
            return subset(ind-1,s,wt);
        }
    }




    public static boolean  dpsubset(int ind,int s,int wt[],boolean dp[][])
    {
        if(dp[ind][s]!=false)
        {
            return dp[ind][s];
        }
        if(s==0)
        {
            return dp[ind][s]=true;
        }
        if(ind==0)
        {
            return dp[ind][s]=false;
        }
        if(wt[ind-1]<=s)
        {
            return dp[ind][s]=dpsubset(ind-1,s-wt[ind-1],wt,dp) || dpsubset(ind-1,s,wt,dp);
        }
        else
        {
            return dpsubset(ind-1,s,wt,dp);
        }
    }

    public static void main(String[] args)
    {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter number of values");
        int n=sc.nextInt();
        int [] wt= new int[n];
        int s=7;
        boolean [][] dp=new boolean[n+1][s+1];
        System.out.println("enter of values");
        for(int i=0;i<n;i++)
        {
            wt[i]=sc.nextInt();
        }

        System.out.println(dpsubset(n,s,wt,dp));
        sc.close();
        

    }
}