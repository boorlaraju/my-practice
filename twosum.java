import java.util.*;
class twosum
{
    public static void two_sum(int arr[],int t)
    {
        // brute force approch to find two sum
        for(int i=0;i<arr.length-1;i++)
        {
            for(int j=1;j<arr.length;j++)
            {
                if(arr[i]+arr[j]==t)
                {
                    System.out.println(i+" "+j);
                    return;
                }
            }
        }
        System.out.println("not found");
    }
    public static void main(String args[])
    {
        int[] arr={11,3,7,9,14,2};
        int target=17;
        int ans[]= new int[2];
        HashMap<Integer,Integer> map= new HashMap<>();
        //optimised way to find two sum
        for(int i=0;i<arr.length;i++)
        {
            int sno=target-arr[i];
            if(map.containsKey(sno))
            {
                ans[0]=map.get(sno);
                ans[1]=i;
                break;

            }
            map.put(arr[i],i);

        }
        
        System.out.println(ans[0]+" "+ans[1]);
        two_sum(arr,target);
    }
}