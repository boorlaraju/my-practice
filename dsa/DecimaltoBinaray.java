public class DecimaltoBinaray
{
    public static String ToBinary(int n)
    {
        String str="";
        while(n!=1)
        {
            if(n%2==0)
            {
                str=str.concat("0");
            }else
            {
                str=str.concat("1");
            }
        }
        //System.out.println(str);
        return str;
    }
    public static String reverseStr(String s)
    {
        return "";
    }
    public static void main(String[] args) {
       String str = ToBinary(13);
       System.out.println(str);
    }
}