#include<stdio.h>
#include<math.h>
#include<limits.h>
#include<stdlib.h>


struct point
{
    int x,y;
};

int partition(struct point p[],int lb,int ub)
{
    int pivot=p[lb].x;
    int start=lb;
    int end=ub;
    while(start<end)
    {
        while (p[start].x<=pivot)
        {
            start++;
        }
        while (p[end].x>pivot)
        {
            end--;
        }
        if(start<end)
        {
            struct point temp=p[start];
            p[start]=p[end];
            p[end]=temp;
        }
    }
    struct point te=p[lb];
    p[lb]=p[end];
    p[end]=te;
    return end;
}

void quicksort(struct point p[],int lb,int ub)
{
    if(lb<ub)
    {
        int loc=partition(p,lb,ub);
        quicksort(p,lb,loc-1);
        quicksort(p,loc+1,ub);
    }
}

double bruteforce(struct point p[],int s,int e)
{
    double min=INT_MAX;
    for(int i=s;i<e;i++)
    {
        for(int j=i+1;j<e;j++)
        {
            double d=sqrt(pow(p[j].x-p[i].x,2)+pow(p[j].y-p[i].y,2));
            if(d<min)
            {
                min=d;
            }
        }
    }
    return min;
}


double cp(struct point p[],int s,int e)
{
    struct point strip[20];
    int k=0;
    if(e-s>2)
    {
        int mid=(s+e)/2;
        double ld=cp(p,s,mid);
        double rd=cp(p,mid+1,e);
        double d=ld>rd?rd:ld;
        for(int i=s;i<=e;i++)
        {
            if(abs(p[mid].x-p[i].x)<d)
            {
                strip[k++]=p[i];
            }
        }
        int bd=bruteforce(strip,0,k-1);
        return d<bd? d:bd;
    }
    else
    {
        return bruteforce(p,s,e);
    }

}

void main()
{
    int n;
    printf("Enter n: ");
    scanf("%d",&n);
    struct point p[n];
    for(int i=0;i<n;i++)
    {
        printf("Enter %d point :",i);
        scanf("%d%d",&p[i].x,&p[i].y);
    }

    quicksort(p,0,n-1);
    double res=cp(p,0,n-1);

    for(int i=0;i<n;i++)
    {
        printf("( %d,%d )\n",p[i].x,p[i].y);
    }
    
    printf("Result: %lf",res);
}