public class longestCommonSubstring {

    public static int LongestCommon_Subsrting(String x,String y,int m,int n,int count)
    {
        if(m==0 || n==0)
        {
            return count;
        }
       
        if(x.charAt(m-1)==(y.charAt(n-1)))
        {
            return  LongestCommon_Subsrting(x, y, m-1, n-1,count+1);
        }
        else 
        {
            return Math.max(count,Math.max(LongestCommon_Subsrting(x, y, m-1, n,0),LongestCommon_Subsrting(x, y, m, n-1,0)));
            
        }

    }
    public static void main(String args[])
    {
        String x="abcdxyz";
        String y="xyzabcd";
        System.out.println(LongestCommon_Subsrting(x, y, x.length(), y.length(),0));

    }
}
