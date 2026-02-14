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
    printf("Enter the no. of points: ");
    scanf("%d",&n);

    struct point p[n];

    for(int i=0;i<n;i++)
    {
        printf("point %d  X and Y : ",i);
        scanf("%d%d",&p[i].x,&p[i].y);

    }

    int count=0;
    for(int i=0;i<n-1;i++)
    {
        for(int j=i+1;j<n;j++)
        {
            int a=p[j].y - p[i].y;
            int b=p[i].x - p[j].x;
            int c=p[i].x*p[j].y - p[i].y*p[j].x;

            int np=0;int nn=0;int f=0;
            for(int k=0;k<n;k++)
            {

                if(k!=i && k!=j && !(p[k].x==0 && p[k].y==0))
                {
                    int val=a*p[k].x+b*p[k].y-c;
                    if(val>0)
                    {
                        np++;
                    }
                    else if(val<0)
                    {
                        nn++;
                    }
                    // if(val==0) count++;
                }
            }
            if(np==0 || nn==0)
            {
                for(int k=0;k<n;k++)
                {
                    if(k!=i &&  k!=j)
                    {
                        printf("%d %d %d\n",a,b,c);
                        int val=a*p[k].x+b*p[k].y-c;
                        if(val==0 && !(p[k].x==0 && p[k].y==0)) 
                        {
                            count++;
                            printf("nn: %d np: %d",nn,np);
                            printf("(%d,%d)",p[k].x,p[k].y);
                        }
                        
                    }
                }
            }

        }
    }
    printf("No. of Edges are : %d",count);
}













// #include<stdio.h>
// struct point
// {
//     int x;
//     int y;
// };

// void main()
// {
//     int n;
//     printf("Enter the no. of points: ");
//     scanf("%d",&n);

//     struct point p[n];

//     for(int i=0;i<n;i++)
//     {
//         printf("point %d  X and Y : ",i);
//         scanf("%d%d",&p[i].x,&p[i].y);

//     }
        
//     int a,b,c,val;

//     for(int i=0;i<n-1;i++)
//     {
//         for(int j=i+1;j<n;j++)
//         {
//             a=p[j].y-p[i].y;
//             b=p[i].x-p[j].x;
//             c=p[i].x*p[j].y-p[i].y*p[j].x;

//             int np=0;int nn=0;
//             for(int k=0;k<n;k++)
//             {
//                 val=a*p[k].x+b*p[k].y-c;

//                 if(val>0) 
//                 {
//                     np++;
//                 }
//                 else if(val<0)
//                 {
//                     nn++;
//                 }
//             }
//             if(np==0 || nn==0)
//             {
//                 // printf("\nConvex points are: (%d,%d) and (%d,%d)",p[i].x,p[i].y,p[j].x,p[j].y);
//             }
//         }
//     }
// }