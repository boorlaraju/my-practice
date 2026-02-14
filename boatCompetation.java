import java.util.Scanner;

public class boatCompetation {

    public static void main(String[] args )
    {
      
        Scanner sc= new Scanner(System.in);
        int t=sc.nextInt();
        while(t-- >0)
        {
            int n=sc.nextInt();
            int wt[]= new int[n];
            for(int i=0;i<n;i++)
            {
                wt[i]=sc.nextInt();
            }
            int max=0;
            int count;
            for(int i=2;i<= 2*n;i++)
            {
                 count=0;
                for(int j=0;j<n-1;j++)
                {
                    for(int k=i+1;k<n;k++)
                    {
                        if(wt[i]+wt[j]==i)
                        {
                            count++;
                        }
                    }
                }
                max=Math.max(max,count);
            }
            System.out.println(max);


        }
        sc.close();
    }
    
}
