import java.util.Arrays;
import java.util.Scanner;

public class BeautifulYear {

    public static boolean check(int y)
    {
        int arr[]= new int[4];
        int k=0;
        while(y>0)
        {
            int r=y%10;
            arr[k]=r;
            k++;
            y=y/10;

        }
        Arrays.sort(arr);
        for(int i=0;i<arr.length-1;i++)
        {
           
            if(arr[i]==arr[i+1])
            {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        int y=sc.nextInt();
        y++;
        while(!check(y))
        {
            y++;
        }
        System.out.println(y);
        sc.close();
        
    }
    
}
