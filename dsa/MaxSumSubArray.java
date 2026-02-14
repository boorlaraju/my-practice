package dsa;

public class MaxSumSubArray {

    private static int MaxSum(int[] arr)
    {
        int n=arr.length;
        int max=Integer.MIN_VALUE;
        int sum=0;
        for(int i=0;i<n;i++)
        {
            sum=0;
            for(int j=i;j<n;j++)
            {
                sum+=arr[j];
                if(sum>max)
                {
                    max=sum;
                }
            }
        }
        return max;
    }
    private static int kadanes_algo(int[] arr)
    {
        int max=Integer.MIN_VALUE;
        int sum=0;
        int start,arr_start=0,arr_end=0;
        start=0;
        
        for(int i=0;i<arr.length;i++)
        {
            sum+=arr[i];
             if(max<sum)
             {
                arr_start=start;
                max=sum;
                arr_end=i;
             }
            if(sum<0)
            { 
                sum=0;
                start=i;
            }

        }
        System.out.println("start = "+arr_start+" end = "+arr_end);
        return max;
    }

    public static void main(String args[])
    {
        int arr[]={1,3,4,-10,-2,-1,-7,};
        System.out.println(MaxSum(arr));
        System.out.println(kadanes_algo(arr));
    }
    
}
