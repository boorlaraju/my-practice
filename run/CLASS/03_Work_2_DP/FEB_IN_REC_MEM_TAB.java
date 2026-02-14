public class FEB_IN_REC_MEM_TAB
{
    public static int Fib_rec(int n)
    {
        if(n<0){ return -1; }
        if(n==1 || n==0)
        {
            return 1;
        }
        return Fib_rec(n-1)+Fib_rec(n-2);
    }

    public static int fib_rec_mem_dp(int arr[],int n)
    {
        if(arr[n]!=0) return arr[n];
        if(n==0||n==1)
        {
            arr[n]=1;
            return arr[n];
        }
        arr[n]=fib_rec_mem_dp(arr, n-1)+fib_rec_mem_dp(arr, n-2);
        return arr[n];
    }

    public static int Fib_tab(int arr[],int n)
    {
        for(int i=0;i<=n;i++)
        {
            if(i==0 || i== 1)
            {
                // arr[i]=i;  //this is for include the 0 as fib number
                arr[i]=1;     //told by sir to not include 0 as fib number
            }
            else
            {
                arr[i]=arr[i-1]+arr[i-2];
            }
        }
        return arr[n];
    }

    public static void main(String[] args) 
    {
        int n=5;    
        // int res=Fib_rec(5);
        // int res=fib_rec_mem_dp(new int[n+1],n);   //we have to create arr[n+1]; 
        int res=Fib_tab(new int[n+1],n);             //length becz we have n+1 recurions.
        System.out.println(res);
    }
}