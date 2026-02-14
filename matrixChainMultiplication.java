public class matrixChainMultiplication {

    public static int matrixChain( int arr[], int i, int j )
    {
        int min=Integer.MAX_VALUE;
        if(i==j)
        {
            return 0;
        }
        for( int k=i; k<j ; k++ )
        {
            int count= arr[k-1]*arr[k]*arr[j] + matrixChain(arr,i, k) + matrixChain(arr, k+1, j);
            min=Math.min(min,count);
        }
        return min;
    }
    public static void main(String args[])
    {
        int[] arr={40, 20, 30, 10, 30};
        System.out.println(matrixChain(arr, 1, arr.length-1));

    }
    
}
