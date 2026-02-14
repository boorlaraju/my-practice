package dsa;

import java.util.Arrays;
import java.util.Scanner;
import java.util.Set;
import java.util.Collections;
import java.util.HashSet;

public class removeDuplicate {
    public static int removeduplicate(int arr[])
    {
        int n=arr.length;
        int i=0;
        for(int j=1;j<n;j++)
        {
            if(arr[i]!=arr[j])
            {
                arr[i+1]=arr[j];
                i++;
                
            }
        }
        return i+1;
    }


    public static HashSet<Integer> remove(int arr[])
    {
        int n=arr.length;
        HashSet<Integer> s =new HashSet<Integer>();
        s.add(arr[0]);
        for(int i=1;i<n;i++)
        {
            s.add(arr[i]);
        }
        return s;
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
        Arrays.sort(arr);
        int k=removeduplicate(arr);
        for(int i=0;i<k;i++)
        {
            System.out.print(arr[i]+" ");
        }
        HashSet<Integer> s=new HashSet<Integer>();
        s=remove(arr);
        System.out.println(s);
        sc.close();


    }
    
}
