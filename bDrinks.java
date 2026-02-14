import java.util.Scanner;

public class bDrinks {

    public static void main(String[] args) {
        
        Scanner sc= new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]= new int[n];
        float sum=0;
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
            sum=sum+arr[i];
        }
        float ans= (float)(sum/100) /(float)n ;
        System.out.println(ans*100);
      

        

    }
    
}
