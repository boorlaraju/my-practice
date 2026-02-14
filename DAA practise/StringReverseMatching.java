import java.util.Scanner;

public class StringReverseMatching {

     public static void StringMatch(String str1,String str2)
    {

        int n1=str1.length();
        int n2=str2.length();
        int flag=0;
        int index=0;
        for(int i=0;i<=n1-n2;i++)
        {
            if(str1.charAt(i)==str2.charAt(str2.length()-1))
            {
                flag=0;
                index=i;
                for(int j=str2.length()-1;j>=0;j--)
                {
                    if(str1.charAt(i)!=str2.charAt(j))
                    {
                        flag=1;
                        break;
                    }
                    i++;
                }
            }
        }
        if(flag==0)
        {
            System.out.println("String matching found at index "+index);
        }
        else
        {
            System.out.println("String matching not found");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter string 1");
        String str1=sc.next();
        System.out.println("enter string 2");
        String str2=sc.next();
        StringMatch(str1, str2);
        sc.close();
    }
    
    
}
