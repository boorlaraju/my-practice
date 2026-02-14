import java.util.*;

public class divisibilityTest {

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int t=sc.nextInt();
        while(t>0)
        {
            int a,b;
            int c=0;
            a=sc.nextInt();
            b=sc.nextInt();
            if(a%b==0)
            {
                System.out.println(c);
            }
            else
            {
                int rem=a%b;
                System.out.println(b-rem);

            }
          

            t--;
        }
    }
    
}
