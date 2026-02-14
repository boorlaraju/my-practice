package dsa;

public class binary_decimal {
    public static String reverse(String s)
    {
        char c[]=s.toCharArray();
        int n=c.length-1;
       

       for(int i=0;i<=n/2;i++)
        {
            char t=c[i];
            c[i]=c[n-i];
            c[n-i]=t;

        }
        String str=String.valueOf(c);
        //String str=new String(c);
        return str;
    }

    public static String convertBinary(int n)
    {
        String res="";
        while(n>0)
        {
            if(n%2==1)
            {
                res+="1";
            }
            if(n%2==0)
            {
                res+="0";
            }
            n=n/2;
        }
         return reverse(res);
    }

    public static int converDesical(String str)
    {
        char ch[]=str.toCharArray();
        int n=ch.length-1;
        int num=0,p2=1;
        for(int i=n;i>=0;i--)
        {
            if(ch[i]=='1')
            {
                num=num+(p2*1);
            }
            p2=p2*2;
        }
        return num;
    }
    public static void main(String args[])
    {
        int n=10;
        System.out.println(reverse("raju"));
        System.out.println(convertBinary(n));
        System.out.println(converDesical("10101"));

    }
    
}
