import java.util.*;

public class Stair_case {

    public static int CountWays(int steps)
    {
        if(steps<=1)
        {
            return steps;
        }
        return CountWays(steps-1)+CountWays(steps-2);   //it is the statment of the fibanacii
    }

    public static int memorization(int arr[],int n)
    {
        if(arr[n]!=0) return arr[n];
        if(n==0 || n==1)
        {
            arr[n]=n;
            return arr[n];
        }
        else
        {
            arr[n]=memorization(arr,n-1)+memorization(arr,n-2);
            return arr[n];
        }
    }


    public static int tablulation(int arr[],int n)
    {
        for(int i=0;i<=n;i++)
        {
            if(i==0 ||i==1)
            {
                arr[i]=i;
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
        System.out.print("Enter Number of Steps: ");
        int n=sc.nextInt();
        // int res=CountWays(n+1); //on observing the pattern
        int arr[]=new int[n+2];
        // int res=memorization(arr,n+1);
        // int res=tablulation(arr,n+1);
        System.out.println(res); 


    }



}
