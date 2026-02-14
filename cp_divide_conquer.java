import java.util.*;
class point{
    int x,y;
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
    public void setX(int x) {
        this.x = x;
    }
    public void setY(int y) {
        this.y = y;
    }
}

class cp_divide_conquer
{
    public static void mergesort(point p[],int start,int end)
    {
        int mid;
        if(start<end)
        {
            mid=(start+end)/2;
            mergesort(p,start,mid);
            mergesort(p,mid+1,end);
            merge(p,start,mid,end);
        }

    }
    public static void merge(point p[],int start,int mid,int end)
    {
        point s[]=new point[end+1];
        int i=start;
        int j=mid+1;
        int k=start;
        while(i<=mid && j<=end)
        {
            if(p[i].getX()<p[j].getX())
            {
                // s[k]=new point(p[i].getX(),p[i].getX());
                // k++;i++;
                s[k++]=p[i++];
            }
            else
            {
                // s[k]=new point(p[j].getX(),p[j].getX());
                // k++;j++;
                s[k++]=p[j++];
            }
        }
       while(i<=mid)
       {
        // s[k]=new point(p[i].getX(),p[i].getX());
        // k++;i++;
        
        s[k++]=p[i++];

       }
       while(j<=end)
       {
        // s[k]=new point(p[j].getX(),p[j].getX());
        // k++;j++; 
        s[k++]=p[j++];
       }
       for(int m=start;m<=end;m++)
       {
            // p[m].setX(  s[m].getX()  );
            // p[m].setY(  s[m].getY()  );

            p[m]=s[m];   

       }
    }

    public static void quicksort(point p[],int start,int end)
    {
        int mid;
        if(start<end)
        {
            mid=partision(p,start,end);
            quicksort(p,start,mid-1);
            quicksort(p,mid+1,end);

        }
    }
    public static int partision(point p[],int start,int end)
    {
        int i=start;
        int j=end;
        int pivot=p[start].getX();
        while(i<j)
        {
            while(p[i].getX()<=pivot && i<end)
            {
                i++;
            }
            while(p[j].getX()>pivot && j>start)
            {
                j--;
            }
              
            if(i<j)
            {
                point k;
                k=p[i];
                p[i]=p[j];
                p[j]=k;
            }
        }
        point s;
        s=p[start];
        p[start]=p[j];
        p[j]=s;
        return j;

    }
       
    public static float cp_divideconquer(point p[],int start,int end)
    {
        float ld,rd,d,bd;
        int k=0,mid;
        point s[]= new point[10];
        // if(start< end+1)
        // if(start+1< end)
        if(end-start>2)
        {
            mid=(start+end)/2;
            ld=cp_divideconquer(p,start,mid);
            rd=cp_divideconquer(p, mid+1, end);
            d= ld>rd ? rd:ld;
            for(int i=start;i<=end;i++)
            {
                if(Math.abs(p[i].getX()-p[mid].getX()) < d)
                {
                    s[k]=p[i];
                    k++;
                }
            }

            bd=cp_bruteforce(s,0,k);

            return d>bd ? bd:d;
        }
        else
        {
            return cp_bruteforce(p,start,end+1);
        }
    }


    public static float cp_bruteforce(point p[],int start,int end)
    {
        float min=Float.MAX_VALUE;
        for(int i=start;i<end-1;i++)
        {
            float d=0;
            for(int j=i+1;j<end;j++)
            {
                float x= (p[j].getX()-p[i].getX()) * (p[j].getX()-p[i].getX());
                float y= (p[j].getY()-p[i].getY()) * (p[j].getY()-p[i].getY());
                d=(float) Math.sqrt(x+y);
                if(min>d)
                {
                    min=d;
                }
            }
        }
        return min;
    }




    public static void main(String args[])
    {
        System.out.println("enter the no of points");
        Scanner sc= new Scanner(System.in);
        int n=sc.nextInt();
        point p[]=new point[n];
        for(int i=0;i<n;i++)        
        {
            int x=sc.nextInt();
            int y=sc.nextInt();
            p[i]=new point(x,y);
        }
        System.out.println("after sorting along x axis");


         //mergesort(p,0,n-1);

         try
         {

             quicksort(p, 0, n-1);
         }catch(Exception e)
         {
            e.printStackTrace();
         }


         for(int i=0;i<n;i++)
         {
            System.out.println(p[i].getX()+" "+p[i].getY());
         }
         sc.close();
         try {
            
             float d=cp_divideconquer(p,0,n-1);
             System.out.println("min distance = "+ d);
             
         } catch (Exception e) {
            // TODO: handle exception
            e.printStackTrace();
         }
         float k=cp_bruteforce(p,0,n-1);
         System.out.println("min distance = "+ k);


    }
}