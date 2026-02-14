public class MCM_chain {

    public static int MCM(int[] arr,int i ,int j)
    {
        int min=Integer.MAX_VALUE;
        
        if(i==j)
        {
            return 0;
        }
        for(int k=1;k<j;k++)
        {
            int count=MCM(arr,i,k) + MCM(arr,k+1,j) + arr[i-1]*arr[k]*arr[j];
            if(min>count)
            {
                min=count;
            }
        }
        return min;
    }
    

    public static void main(String args[])
    {
        int[] arr={2,3,4,2,3};
        int ans=MCM(arr,1,arr.length-1);
        System.out.println(ans);

    }
    
}
