//farest point

#include<stdio.h>
#include<math.h>
#include<limits.h>


struct point
{
    int x;
    int y;
};

void main()
{
    int n;
    printf("N: ");
    scanf("%d",&n);

    struct point p[n];

    for(int i=0;i<n;i++)
    {
        printf("%d x and y: ",i);
        scanf("%d%d",&p[i].x,&p[i].y);
    }

    double avg_max=INT_MIN;int ind_x;int ind_y;
    for(int i=0;i<n;i++)
    {
        double sum=0;
        for(int j=0;j<n;j++)
        {
            sum+=sqrt( pow((p[j].x - p[i].x),2) + pow( ( p[j].y - p[i].y ),2 ) );
        }
        double avg_sum=sum/(n-1);
        if(avg_sum>avg_max)
        {
            avg_max=avg_sum;
            ind_x=p[i].x;
            ind_y=p[i].y;
        }
    }
    printf("AVG MAX: ",avg_max);
    printf("Point Village Far: (%d,%d)",ind_x,ind_y);
}