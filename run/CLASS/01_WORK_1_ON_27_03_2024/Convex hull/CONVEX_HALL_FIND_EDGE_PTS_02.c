//formula of straight line : (x-x1)(y2-y1)=(y-y1)(x2-x1);        
        /*
            main logic: 
               -> for a straight line equation the points which are above going to be give value as positive. 
               ->similarly for down we have negative value
               -> now we use this logic: 
                                    
                                    * for a convex hall, first we are going to form the st. line 
                                    * with 2 pts the first two loops are responsible to from the staright line. 
                                    * we have a,b,c values in ax+by-c=0;
                                    * now we itterate the points arry to calculate the entire no. of positive and no. of negative points are observes
                                    * if +ve we increace np++;
                                    * if -ve we increace np++;
                                    * therefore, if we have  np==0 it means the line is down most;
                                    * therefore, if we have  nn==0 it means the line is up most;
                                    ***note: below line pts we get -ve
                                             above line we get +ve


        */


#include<stdio.h>
struct point
{
    int x;
    int y;
};

void main()
{
    int n;
    printf("Enter the no. of points: ");
    scanf("%d",&n);

    struct point p[n];

    for(int i=0;i<n;i++)
    {
        printf("point %d  X and Y : ",i);
        scanf("%d%d",&p[i].x,&p[i].y);

    }
        
    int a,b,c,val;
    
    for(int i=0;i<n-1;i++)
    {
        for(int j=i+1;j<n;j++)
        {
            a=p[j].y-p[i].y;
            b=p[i].x-p[j].x;
            c=p[i].x*p[j].y-p[i].y*p[j].x;

            int np=0;int nn=0;    
            for(int k=0;k<n;k++)
            {
                val=a*p[k].x+b*p[k].y-c;

                if(val>0) 
                {
                    np++;
                }
                else if(val<0)
                {
                    nn++;
                }
            }
            if(np==0 || nn==0)
            {
                printf("\nConvex points are: (%d,%d) and (%d,%d)",p[i].x,p[i].y,p[j].x,p[j].y);
            }
        }
    }
}