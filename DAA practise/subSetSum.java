import java.util.Scanner;

public class subSetSum {

    int val[];
    int n;
    int s;
    subSetSum(int n,int s)
    {
        this.n=n;
        val=new int[n];
    }
    void read()
    {
        System.out.println("enter values array");
        Scanner sc = new Scanner(System.in);
        for(int i=0;i<n;i++)
        {
            val[i]=sc.nextInt();
        }
        sc.close();
    }
    boolean ss(int n,int s)
    {
        if(s==0)
        {
            return true;
        }
        if(n==0)
        {
            return false;
        }
        if(val[n-1]<=s)
        {
            return ss(n-1,s-val[n-1]) || ss(n-1,s);
        }
        else
        {
            return ss(n-1,s);
        }
        

    }
    boolean tabulation(int n,int s)
    {
        boolean dp[][]= new boolean[n+1][s+1];
        for(int i=0;i<=n;i++)
        {
            for(int j=0;j<=s;j++)
            {
                if(j==0)
                {
                    dp[i][j]=true;
                    continue;
                }
                if(i==0)
                {
                    dp[i][j]=false;
                    continue;
                }
                if(val[i-1]<=j)
                {
                    dp[i][j]= dp[i-1][j-val[i-1]] || dp[i-1][j];
                }else
                {
                    dp[i][j]= dp[i-1][j];
                }
            }
        }
        return dp[n][s];
    }


    public static void main(String args[])
    {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter size of array");
        int n=sc.nextInt();
        System.out.println("enter subset sum");
        int s=sc.nextInt();
        subSetSum sub= new subSetSum(n, s);
        sub.read();
        System.out.println(sub.ss(n,s));
        System.out.println(sub.tabulation(n,s));
        sc.close();

    }
    
}
