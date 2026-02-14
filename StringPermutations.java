import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

public class StringPermutations {
      

    public static void permutatins(String s,Vector<String> ds,Vector<Vector<String>> ans,boolean flag[])
    {
        if(ds.size()==s.length())
        {
            ans.add(new Vector<String>(ds));
            return;
        }
        for(int i=0;i<s.length();i++)
        {
            if(!flag[i])
            {
                flag[i]=true;
                char ch=s.charAt(i);
                String str=String.valueOf(ch);
                ds.add(str);
                permutatins(s, ds, ans, flag);
                ds.remove(ds.size()-1);
                flag[i]=false;
            }
        }

    }
    public static void main(String args[])
    {
        String s="abc";
        Vector<Vector<String>> ans= new Vector<Vector<String>>();
        Vector<String> ds = new Vector<String>();
        boolean flag[]=new boolean[s.length()];
        //int n= s.length();
        permutatins(s,ds,ans,flag);
        System.out.println(ans);
        
        
    }
    
}
