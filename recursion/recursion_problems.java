
import java.util.*;

public class recursion_problems {
    public static void print_name(String name,int n)
    {
        if(n==0)
        {
            return;
        }
        System.out.println(name);
        print_name(name,n-1);

    }
    public static void print_linearly(int n)
    {
        if(n==0)
        {
            return;
        }
        print_linearly(n-1);
        System.out.println(n);

    }
    public static void print_backtracking(int i,int n )
    {
        if(i<1)
        {
            return;
        }
        else
        {
            System.out.print(i+" " );
            print_backtracking(i-1, n);
        }
    }
    public static void sum(int i,int sum)
    {
        
        if(i<1)
        {
            System.out.println(sum);
            return;
        }
        else
        {
            sum(i-1,sum+i);
        }

        
    }
    public static int fact(int n)
    {
        if(n==0)
        {
            return 1;
        }
        else
        {
            return n * fact(n-1);
        }
    }
    public static int sum(int n)
    {
        if(n==0)
        {
            return 0;
        }
        else
        {
            return n + sum(n-1);
        }
    }
    public static void swap(int arr[],int l,int r)
    {
        int temp=arr[l];
        arr[l]=arr[r];
        arr[r]=temp;
    }
    public static void reverse(int arr[],int left,int right)
    {
        if(left>=right)
        {
            return;
        }
        else
        {
            swap(arr,left,right);
            reverse(arr,left+1,right-1);
        }
    }


    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        //String name="raju";
        System.out.println("enter number of times");
        int n=sc.nextInt();
        //print_name(name,n);
       // print_linearly(n);
       //print_backtracking(n, n);
       //sum(n,0);
      // System.out.println(sum(n));
      int arr[]=new int[n];
      for(int i=0;i<n;i++)
      {
        arr[i]=sc.nextInt();
      }
      reverse(arr, 0, n-1);
        sc.close();
        for(int i=0;i<n;i++)
      {
        System.out.print(arr[i]+" ");
      }

    }
}
