 package pattern;

public class patterns {

    public static void pattern7(int n)
    {
        for(int i=0;i<n;i++)
        {
            //space
            for(int j=0;j<n-i;j++)
            {
                System.out.print(" ");
            }

            //star
            for(int j=0;j<i;j++)
            {
                System.out.print("*"+" ");
            }

            //space

            for(int j=0;j<n-i;j++)
            {
                System.out.print(" ");
            }
            System.out.println();
        }
    }

    public static void pattern8(int n)
    {
        for(int i=0;i<n;i++)
        {
            //space
            for(int j=0;j<i;j++)
            {
                System.out.print(" ");
            }

            //star
            for(int j=0;j<n-i-1;j++)
            {
                System.out.print("*"+" ");
            }
           
            //space
            for(int j=0;j<i;j++)
            {
                System.out.print(" ");
            }

            
            System.out.println();
        }
    }

    public static void main(String[] args) {
       pattern7(8);
        pattern8(8);
        
    }
}