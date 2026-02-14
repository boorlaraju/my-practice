import java.util.*;
public class fibanocci {
    public static int fib(int n)
    {
        if(n<=1)
        {
            return n;
        }
        else
        {
            return fib(n-1)+fib(n-2);
        }

    }

    public static int dp_fib(int n,int arr[])
    {
        if(arr[n]!=-1)
        {
            return arr[n];
        }
        if(n==1)
        {
            return 1;
        }
        if(n==0)
        {
            return 0;
        }
        else
        {
            return arr[n]=dp_fib(n-1,arr)+dp_fib(n-2,arr);
        }
        
        
    }
    public static int tab_fib(int n,int arr[])
    {
        for(int i=0;i<=n;i++)
        {

            if(i==0)
            {
                arr[i]=0;
            }
            else if(i==1)
            {
                arr[1]=1;
            }
            else
            {
                arr[i]=arr[i-1]+arr[i-2];
            }
        }
        return arr[n];
    }


    

    public static void main(String args[])
    {
       Scanner sc=new Scanner(System.in);
       System.out.println("enter number");
       int n=sc.nextInt();
       //int value=fib(n);
       int arr[]=new int[n+1];
       for(int i=0;i<n+1;i++)
       {
            arr[i]=-1;
       }
       //int value=dp_fib(n,arr);
       int value=tab_fib(n,arr);
       System.out.println(value); 
       sc.close();
    }
    
}
