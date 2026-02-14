public class SUM_OF_SUB_SETS {
    
    public static int rec_soss(int arr[],int n,int t)
    {
        if(t==0)
        {
            return 1;
        }
        if(n==0)   //remember It should second 
        {
            return 0;
        }
        if(arr[n-1]<=t)
        {
            return rec_soss(arr,n-1,t-arr[n-1])+ rec_soss(arr, n-1, t);
        }
        else
        {
            return rec_soss(arr,n-1,t);
        }
    }

    public static int mem_soss(int temp[][],int arr[],int n,int t)
    {
        if(temp[n][t]!=0) return temp[n][t];
        if(t==0)
        {
            temp[n][t]=1;
            return temp[n][t];
        }
        if(n==0)
        {
            temp[n][t]=0;
            return temp[n][t];
        }
        if(arr[n-1]<=t)
        {
            temp[n][t]=mem_soss(temp,arr,n-1,t-arr[n-1])+mem_soss(temp,arr,n-1,t);
            return temp[n][t];
        }
        else
        {
            temp[n][t]=mem_soss(temp,arr,n-1,t);
            return temp[n][t];
        }   
    }

    public static int tab_soss(int temp[][],int arr[],int n,int t)
    {
        for(int i=0;i<=n;i++)
        {
            for(int j=0;j<=t;j++)
            {
                if(j==0)
                {
                    temp[i][j]=1;continue;
                }
                if(i==0)
                {
                    temp[i][j]=0;continue;
                }
                else if(arr[i-1]<=j)
                {
                    temp[i][j]=temp[i-1][j-arr[i-1]]+temp[i-1][j];
                }
                else
                {
                    temp[i][j]=temp[i-1][j];
                }
            }
        }
        return temp[n][t];
    }


    public static void main(String args[])
    {
        int arr[]={3,5,6,2,1};
        int t=3;
        int n=arr.length;
        int res=rec_soss(arr,n,t);
        int temp[][]=new int[n+1][t+1];

        // int res=mem_soss(temp,arr,n,t);
        // int res=tab_soss(temp,arr,n,t);
        System.out.println(res);

        System.out.println("Use of temp Array: ");
        for(int y[]:temp)
        {
            for(int x:y)
            {
                System.out.print(x+" ");
            }
            System.out.println();
        }
    }
}
