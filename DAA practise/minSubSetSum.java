public class minSubSetSum {

    public static int minSubSetDiff(int arr[],int n,int sum,int tsum)
    {
        if(n==0)
        {
            return (int)Math.abs((tsum-sum)-sum);
        }
        return Math.min(minSubSetDiff(arr, n-1, sum+arr[n-1], tsum),minSubSetDiff(arr, n-1, sum, tsum));
    }
    public static void main(String args[])
    {
        int arr[]={1,2,3,5,4};
        int diff=minSubSetDiff(arr, 5, 0, 15);
        System.out.println("min diff"+ diff);

    }
    
}
