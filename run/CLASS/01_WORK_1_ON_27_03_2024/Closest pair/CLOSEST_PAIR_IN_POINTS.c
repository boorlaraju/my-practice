#include<stdio.h>
#include<math.h>
#include<limits.h>

struct point
{
    int x;
    int y;
};

int main()
{
    int n;
    printf("Enter the no. of points: ");
    scanf("%d",&n);
    // Declaring the points
    struct point p[n];

    for(int i=0;i<n;i++)
    {
        printf("point %d  X and Y : ",i);
        scanf("%d%d",&p[i].x,&p[i].y);
    }

    int min=INT_MAX;int ind_x1;int ind_y1;int ind_x2;int ind_y2;

    for(int i=0;i<n-1;i++)  //skip that point we are starting suppose p1 we start we go till p[n-2];
    {
        for(int j=i+1;j<n;j++) //pick p1 and start computing with p2;
        {
            int d=sqrt(pow((p[i].x-p[j].x),2)+pow((p[i].y-p[j].y),2)); //pic the sqrt distance formula
            if(d<min) 
            {
                min=d;
                ind_x1=p[i].x;
                ind_y1=p[i].y;
                ind_x2=p[j].x;
                ind_y2=p[j].y;
            }
        }
    }

    printf("Minimum Distance is : %d ",min);
    printf("\nBetween points (%d,%d) and (%d,%d)",ind_x1,ind_y1,ind_x2,ind_y2);

    // (0,1),(1,0) and (0,0) it is failed to calculate equal points 


}
