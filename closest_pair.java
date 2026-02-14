import java.util.*;

class point
{
    private int x;
    private int y;
    point(int x,int y)
    {
        this.x=x;
        this.y=y;
    }
    public int getX() {
        return x;
    }
    public int getY() {
        return y;
    }
}

public class closest_pair {
    public static double brute_force(point p[],int start,int end)
    {
        double min=Double.MAX_VALUE;
        double d=0;
        for(int i=start;i<end-1;i++)
        {
            for(int j=start+1;j<end;j++)
            {
                double x= (p[j].getX()-p[i].getX())*(p[j].getX()-p[i].getX());
                double y=(p[j].getY()-p[i].getY())*( p[j].getY()-p[i].getY());
                d=Math.sqrt(x + y);
                if(min>d)
                {
                    min=d;
                }
            }
        }
        return min;
    }
    public static double closest_pair_divide(point p[],int start,int end)
    {
        double ld,rd;
        int mid;
        double d,bd;
        int k=0;
        point s[]=new point [10];
        
        if(end>start+1)
        {
            mid=(start+end)/2;
            ld=closest_pair_divide( p,start,mid);
            rd=closest_pair_divide(p,mid+1,end);
            d=ld>rd?rd:ld;

    
            for(int i=start;i<=end;i++)
            {
                if(Math.abs( p[i].getX()-p[mid].getX() )<d)
                {
                    s[k++]=p[i];
                }
            }
            bd=brute_force(s,0,k);
            return bd>d?d:bd;
        }
        else
        {
            return brute_force(p, start,end+1);
        }
    }

    public static void main(String args[])
    {
        int x,y;
        Scanner sc= new Scanner(System.in);
        System.out.println("enter number of points");
        int n=sc.nextInt();
        point p[]= new point[n];
        for(int i=0;i<n;i++)
        {
            x=sc.nextInt();
            y=sc.nextInt();
            p[i]=new point(x,y);

        }
        double d=closest_pair_divide(p, 0,n-1);
        System.out.println(d);
        double k=brute_force(p, 0,n-1);
        System.out.println(k);
        sc.close();
    }
    
}
