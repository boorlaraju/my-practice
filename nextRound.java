import java.util.*;
public class nextRound {
    
    public static void main(String[] args)
    {
        Scanner sc= new Scanner(System.in);
        int n=sc.nextInt();
        int k=sc.nextInt();
        int part[]= new int[n];
        int adv=0;
        for(int i=0;i<n;i++)
        {
            part[i]=sc.nextInt();
          
        }
        
        for(int i=0;i<n;i++)
        {
            if(part[i]>=part[k-1])
            {
                if(part[i]>0)
                {

                    adv++;
                }
            }
          
        }

        System.out.println(adv);
        sc.close();
        
    }
    
}
