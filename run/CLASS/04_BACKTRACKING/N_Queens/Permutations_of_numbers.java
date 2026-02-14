import java.util.Arrays;
public class Permutations_of_numbers {
    
    public static boolean isSafe(int i,int pos,int ans[])
    {
            for(int j=0;j<pos;j++)
            {
                if(i==ans[j])
                {
                    return false;
                }
            }
        return true;
    }
    
    public static void per(int arr[],int pos,int ans[])
    {
        if(pos==arr.length)
        {
            System.out.println(Arrays.toString(ans));
            return;
        }
        for(int i=0;i<arr.length;i++)
        {
            if(isSafe(arr[i],pos,ans))
            {
                
                ans[pos]=arr[i];
                per(arr,pos+1,ans);
            }
        }
    }
    public static void main(String args[])
    {
        int arr[]={1,2,3}; int pos=0;
        int ans[]=new int[arr.length];
        per(arr,pos,ans);


    }
}
