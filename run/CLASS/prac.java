import java.util.ArrayList;
public class prac {
    
    public static void per(int arr[],ArrayList<ArrayList<Integer>> res,ArrayList<Integer> temp,int pos)
    {

        if(arr.length==temp.size())
        {
            // res.add(new ArrayList(temp));
            res.add(temp);
            return;
        }
        for(int i=0;i<arr.length;i++)
        {
            if(!temp.contains(arr[i]))
            {
                temp.add(arr[i]);
                per(arr,res,temp,pos+1);
                temp.remove(pos);
            }
        }
    }


    public static void main(String args[])
    {
        ArrayList<ArrayList<Integer>> res=new ArrayList<>();
        ArrayList<Integer> temp=new ArrayList<>();
        int arr[]={1,2,3};
        // per(arr,res,temp,0);
        temp.add(1);
        res.add(new ArrayList<>(temp));
        // res.add(new ArrayList<>(arr));/
        ArrayList<i> l=new ArrayList<>();
        l.add(arr);
        System.out.println(l);
    }
}
