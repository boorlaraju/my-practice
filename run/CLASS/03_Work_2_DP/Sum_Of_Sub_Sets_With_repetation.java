public class Sum_Of_Sub_Sets_With_repetation
{
    public static int find_rec(int arr[],int n,int t)
    {
        if(t==0) return 1;
        if(n==0) return 0;
        if(arr[n-1]<=t)
        {
            return find_rec(arr,n,t-arr[n-1])+find_rec(arr,n-1,t);
        }
        else
        {
            return find_rec(arr, n-1, t);
        }
    }

    public static void main(String args[])
    {
        int arr[]={3,5,6,2,1};
        int t=3;
        int n=arr.length;

        int res=find_rec(arr,n,t);
        System.out.println(res);
    }
}
