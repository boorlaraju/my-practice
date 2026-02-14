import java.util.Scanner;

public class easyProblemCodeForces {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        int res[]= new int[n];
        for(int i=0;i<n;i++)
        {
            res[i]=sc.nextInt();
           
        }
        int clue=0;
        for(int i=0;i<n;i++)
        {
            if(res[i]==1)
            {
                System.out.println("HARD");
                clue=1;
                break;
            }    
        }
        if(clue==0)
        {

            System.out.println("EASY");
        }
        sc.close();

    }
    
}
