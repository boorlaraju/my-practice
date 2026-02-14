import java.util.Scanner;

public class MatrixChainMultiplication {

    int a[];
    int n;
    int dp[][];
    MatrixChainMultiplication( int n)
    {
        this.n=n;
        a=new int[n];
        dp=new int[n+1][n+1];

    }
    void read()
    {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter array");
        for(int i=0;i<n;i++)
        {
            a[i]=sc.nextInt();
        }
        sc.close();
    }
    int MCM(int n,int i,int j)
    {
        if(i==j)
        {
            return 0;
        }
        int  min=Integer.MAX_VALUE;
        for(int k=i;k<j;k++)
        {
            int count=a[i-1]*a[k]*a[j] + MCM(n, i, k) +MCM(n,k+1,j);
            if(min>count)
            {
                min=count;
            }
        }
        return min;
    }
    int MCM_memorisation(int n,int i,int j)
    {
        if(i==j)
        {
            return dp[i][j]=0;
        }
        int  min=Integer.MAX_VALUE;
        for(int k=i;k<j;k++)
        {
            int count=a[i-1]*a[k]*a[j] + MCM(n, i, k) +MCM(n,k+1,j);
            if(min>count)
            {
                min=count;
            }
        }
        return dp[i][j]=min;
    }

    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter size of 1 d array");
        int n=sc.nextInt();
        MatrixChainMultiplication m= new MatrixChainMultiplication(n);
        m.read();
        System.out.println(m.MCM(n,1,n-1));
        System.out.println(m.MCM_memorisation(n,1,n-1));

        sc.close();

    }
    
}
