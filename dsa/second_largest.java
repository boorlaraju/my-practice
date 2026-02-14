package dsa;

import java.util.Arrays;
import java.util.Scanner;

public class second_largest {

    public static int secondlargest(int [] arr)
    {
        int slargest=-1;
        int largest=arr[0];
        int n=arr.length;
        for(int i=1;i<n;i++)
        {
            if(arr[i]>largest)
            {
                slargest=largest;
                largest=arr[i];
            }
        }
        return slargest;
    }

    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter size of array");
        int n=sc.nextInt();
        System.out.println("enter the elements of array");
        int arr[]=new int[n];
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }
        //Arrays.sort(arr);
        System.out.println(secondlargest(arr));
        sc.close();

    }
    
}
