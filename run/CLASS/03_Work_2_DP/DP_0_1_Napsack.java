// import java.util.*;
public class DP_0_1_Napsack {

    static int wt[]={3,2,5,4};
    static int val[]={20,16,45,40};

    public static int rec_ks(int n,int w)
    {
        if(n==0 || w==0)
        {
            return 0;
        }
        if(w>=wt[n-1])
        {
            return Math.max(val[n-1]+rec_ks(n-1,w-wt[n-1]),rec_ks(n-1,w));
        }
        else
        {
            return rec_ks(n-1,w);
        }
    }

    public static int mem_ks(int n,int w,int arr[][])
    {
        if(arr[n][w]!=0) return arr[n][w];
        if(n==0 || w==0)
        {
            arr[n][w]=0;
            return arr[n][w];
        }
        if(wt[n-1]<=w)
        {
            arr[n][w]= Math.max(val[n-1]+mem_ks(n-1,w-wt[n-1],arr) , mem_ks(n-1,w,arr));
            return arr[n][w];
        }
        else
        {
           arr[n][w]= mem_ks(n-1,w,arr);
           return arr[n][w];
        }
    }

    public static int tab_ks(int n,int w,int arr[][])
    {
        for(int i=0;i<=n;i++)
        {
            for(int j=0;j<=w;j++)
            {
                if(i==0 || j==0 )
                {
                    arr[i][j]=0;
                }
                else if(wt[i-1]<=j)  //here else is required By mistke if you write if other than else if it may cause array index out of bounds bcz of when i=0 ; i-1th position is not given
                {
                    arr[i][j]=Math.max( val[i-1]+arr[i-1][j-wt[i-1]] , arr[i-1][j] );
                }
                else
                {
                    arr[i][j]=arr[i-1][j];
                }
            }
        }
        return arr[n][w];
    }


    public static void main(String[] args) 
    {
        int w=8; //weight of bag
        int n=wt.length; //Number of items
        // int res=rec_ks(,w);
        int arr[][]=new int[n+1][w+1];
        // int res=mem_ks(n,w,arr);
        int res=tab_ks(n,w,arr);
        System.out.println(res);

        System.out.println("Temp Array Use:");
        for(int y[]:arr)
        {
            for(int x: y)
            {
                System.out.print(x+" ");
            }
            System.out.println();
        }
    }
}
