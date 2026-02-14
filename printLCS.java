import java.util.Vector;

public class printLCS {

    public static Vector<Character> common_subsequence(String x,String y,int m,int n,Vector<Character> vec)
    {
        if(n==0 || m==0)
        {
            return vec;
        }
        if(x.charAt(m-1)==y.charAt(n-1))
        {
            vec.add(x.charAt(m-1));
            return common_subsequence(x, y, m-1, n-1, vec);
        }
        else
        {
           Vector<Character> ll= common_subsequence(x, y, m-1, n,new Vector<>(vec));
           Vector<Character> rr=common_subsequence(x, y, m, n-1,new Vector<>(vec));
           if(ll.size()>=rr.size())
           {
            return ll;
           }
           else
           {
            return rr;
           }
        }
    }
    public static String reverse(String b)
    {
        int n=b.length();
        char[]ch =b.toCharArray();
        
        for(int i=0;i<n/2;i++)
        {
            char c;
            c=ch[i];
            ch[n-i];
        }
    }

    public static void main(String args[])
    {
        String x="abdefg";
        String y="abcdkilm";
        Vector<Character> vec=new Vector<Character>();
        Vector<Character> ch=common_subsequence(x, y, x.length(),y.length(),vec);
        StringBuilder b=new StringBuilder();
        for(Character c:ch)
        {
            b.append(c);
        }
        String str=b.toString();
    
        System.out.println(reverse(str));
    }
    
}
