import java.util.Scanner;
class closestpair{
    float x,y;
    closestpair(float x,float y)
    {
        this.x=x;
        this.y=y;
    }
    public static void main(String args[])
    {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter number of points");
        int n=sc.nextInt();
        closestpair cp[]= new closestpair[n];
        System.out.println("enter the points");
        for(int i=0;i<n;i++)
        {
            float x,y;
            x=sc.nextFloat();
            y=sc.nextFloat();
            cp[i]=new closestpair(x, y);
        }
        int a1=0,a2=0,b1=0,b2=0;

        float min=Float.MAX_VALUE;
        for(int i=0;i<n-1;i++)
        {
            for(int j=i+1;j<n;j++)
            {
                float x=cp[j].x-cp[i].x;
                float y=cp[j].y-cp[i].y;
                float d=(float)Math.sqrt((x*x) + (y*y));
                if(min>d)
                {
                    min=d;
                    a1=(int)cp[i].x;
                    b1=(int)cp[i].y;
                    a2=(int)cp[j].x;
                    b2=(int)cp[j].y;
                }
            }
        }
        System.out.println("distamce="+min);

        System.out.println("x1="+a1+" "+"y1="+b1);
        System.out.println("x2="+a2+" "+"y2="+b2);
        sc.close();

    }
}