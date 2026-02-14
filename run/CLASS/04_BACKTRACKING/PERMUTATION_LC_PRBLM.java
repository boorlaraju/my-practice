import java.util.*;

public class PERMUTATION_LC_PRBLM {

    public static void per(int arr[],int pos,List<List<Integer>> res,List<Integer> temp)
    {
        // if(temp.size()==arr.length)
        if(pos==arr.length)
        {
            res.add(new ArrayList<>(temp));
            return;
        }
        for(int i=0;i<arr.length;i++)
        {
            if(!temp.contains(arr[i]))
            {
                temp.add(pos,arr[i]);
                per(arr,pos+1,res,temp);
                temp.remove(pos);
            }
        }
    }
    
    public static void main(String args[])
    {
        List<List<Integer>> res=new ArrayList<>();
        List<Integer> temp=new ArrayList<>();
        int arr[]={1,2,3};
        per(arr,0,res,temp);
        System.out.println(res);

    }
}
