


public class frog_jump {
    public static int frog(int n,int arr[])
    {
        if(n==0)
        {
            return 0;
        }
        int left=frog(n-1,arr)+ Math.abs(arr[n]-arr[n-1]);
        int right=Integer.MAX_VALUE;
        if(n>1)
        {
            right=frog(n-2,arr)+ Math.abs(arr[n]-arr[n-2]);
        }

       return Math.min(left,right);


    }

    public static int dp_frogjump(int n,int arr[],int dp[])
    {
        if(dp[n]!=-1)
        {
            return dp[n];
        }
        if(n==0)
        {
            return 0;
        }
        int left=dp_frogjump(n-1,arr,dp)+ Math.abs(arr[n]-arr[n-1]);
        dp[n]=left;
        int right=Integer.MAX_VALUE;
        if(n>1)
        {
            right=dp_frogjump(n-2,arr,dp)+ Math.abs(arr[n]-arr[n-2]);
            dp[n]=right;
        }
        return Math.min(left,right);
    }


    public static int tabular_frog(int n,int arr[],int dp[])
    {
        dp[0]=0;
        for(int i=1;i<=n;i++)
        {
            int left=dp[i-1]+ Math.abs(arr[i]-arr[i-1]);
            int right=Integer.MAX_VALUE;
            if(i>1)
            {
                 right =dp[i-2]+Math.abs(arr[i]-arr[i-2]);
            }

            dp[i]=Math.min(left,right);
        }
        return dp[n];
    }


    public static void main(String args[])
    {
        //int arr[]={10,20,30,10};
        int arr[]={30,10,60,10,60,50};
        int n=arr.length;
        int dp[]=new int[n];
        for(int i=0;i<n;i++)
        {
            dp[i]=-1;
        }
        int value=tabular_frog( arr.length-1, arr,dp);
        System.out.println("value="+value);
        
    }
    
}
