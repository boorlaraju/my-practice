import java.util.Scanner;

public class yes {

    public static void main(String[] args) {
         
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-- > 0)
        {
            String str=sc.next();
            String str1=str.toLowerCase();
            if(str1.equals("yes"))
            {
                System.out.println("YES");
            }else
            {
                System.out.println("NO");
            }
        }
        sc.close();
    }
    
}
