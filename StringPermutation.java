import java.util.Vector;

public class StringPermutation 
{
    public static Vector<String> permutations(String ip)
    {
        String op = "";
        Vector<String> str= new Vector<String>();

        permute(ip,op,str);
        return str;
    }

    public static void permute(String ip,String op,Vector<String> str)
    {
        if(ip.length()==0)
        {
            str.add(op);
            return;
        }
        for(int i=0;i<ip.length();i++)
        {
            String newip=ip.substring(0, i)+ip.substring(i+1);
            String opnew= op+ip.charAt(i);
            permute(newip, opnew, str);
        }
    }
    public static Vector<String> String_permute(String ip)
    {
        
        Vector<String> str= new Vector<String>();

        permutation(ip,0,ip.length()-1,str);
        return str;
    }
    public static void permutation(String ip,int l,int r,Vector<String> str)
    {
        if(l==r)
        {
            str.add(ip);
            return;
        }
        else
        {
            for(int i=l;i<ip.length();i++)
            {
                ip=swap(ip,l,i);
                permutation(ip,l+1, r,str);
                ip=swap(ip,l,i);
            }
        }
    }

    public static String swap(String str,int i,int j)
    {
        char[] ch=str.toCharArray();
        char t=ch[i];
        ch[i]=ch[j];
        ch[j]=t;
        String s=String.valueOf(ch);
        return s;
        
    }


    public static void main(String args[])
    {
        String str="abc";
        System.out.println(String_permute(str));
    }
    
}
