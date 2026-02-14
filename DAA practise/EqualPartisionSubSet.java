import java.util.Scanner;

public class EqualPartisionSubSet {

    int val[];
    int n;
    int s=0;
    
    EqualPartisionSubSet(int n)
    {
        this.n=n;
        val=new int[n];
    }
    void read()
    {
        System.out.println("enter values array");
        Scanner sc = new Scanner(System.in);
        
        for(int i=0;i<n;i++)
        {
            val[i]=sc.nextInt();
            s=s+val[i];
        }
        sc.close();
    }

    boolean EqualSubSet(int n)
    {
        if(s%2!=0)
        {
            return false;
        }else if(s%2==0)
        {
            return ss(n,s/2);
        }
        return false;
    }
    boolean ss(int n,int s)
    {
        if(s==0)
        {
            return true;
        }
        if(n==0)
        {
            return false;
        }
        if(val[n-1]<=s)
        {
            return ss(n-1,s-val[n-1]) || ss(n-1,s);
        }else
        {
            return ss(n-1,s);
        }
        
    }

    public static void main(String args[])
    {

        Scanner sc= new Scanner(System.in);
        System.out.println("enter size of array");
        int n=sc.nextInt();
        
        EqualPartisionSubSet sub= new EqualPartisionSubSet(n);
        sub.read();
        System.out.println(sub.EqualSubSet(n));
        //System.out.println(sub.ss(n,sub.s/2));
        //System.out.println(sub.tabulation(n,s));
        sc.close();
    }

    
}
