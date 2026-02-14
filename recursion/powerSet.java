public class powerSet
{
    public static void main(String[] args) {
        String s="abc";
        setsets(0, s, "");
        permute(s, 0, 2);
        
    }

    public static void setsets(int index ,String s ,String current)
    {
        if(index==s.length())
        {
            System.out.println(current);
            return;
        }
        setsets(index+1, s, current+s.charAt(index));
        setsets(index+1, s, current);
    }

    public static void permute(String str, int left,int right)
    {
        if(left == right)
        {
            System.out.println(str);
            return;
        }else
        {

            for(int i=left;i<=right;i++)
            {
                str = swap(str, left ,i);
                permute(str, left+1, right);
                str = swap(str, left ,i);
            }
        }
    }

    public static String swap(String str, int i, int j) {
        char[] charArray = str.toCharArray();
        char temp = charArray[i];
        charArray[i] = charArray[j];
        charArray[j] = temp;
        return String.valueOf(charArray);
    }
}