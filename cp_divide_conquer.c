#include<stdio.h>
#include<math.h>
struct point
{
    int x,y;
};
void merge(struct point p[],int start,int mid,int end)
{
    int i=start;
    int j=mid+1;
    struct point s[end+1];
    int k=start;
    while(i<=end && j<=end)
    {
        if(p[i].x<p[j].x)
        {
            // s[k].x=p[i].x;
            // s[k].y=p[i].y;
            // k++;i++;
            s[k++]=p[i++];
        }
        else
        {
            // s[k].x=p[j].x;
            // s[k].y=p[j].y;
            // k++;j++;
            s[k++]=p[j++];
        }
    }
    while(i<=mid)
    {
        // s[k].x=p[i].x;
        // s[k].y=p[i].y;
        // k++;i++;
        s[k++]=p[i++];
    }
    while(j<=end)
    {
        s[k++]=p[j++];
        // s[k].x=p[j].x;
        // s[k].y=p[j].y;
        // k++;j++;
    }
    for(int i=start;i<=end;i++)
    {
        //p[i]=s[i];
        p[i].x=s[i].x;
        p[i].y=s[i].y;
        
    }
}
void mergesort(struct point p[],int start,int end)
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
int main()
{
    int n;
    printf("enter the number of points");
    scanf("%d",&n);
    struct point p[n];
    for(int i=0;i<n;i++)
    {
        scanf("%d",&p[i].x);
        scanf("%d",&p[i].y);
    }
    mergesort(p,0,n-1);
    for(int i=0;i<n;i++)
    {
        printf("%d",p[i].x);
        printf("%d",p[i].y);
    }
    
}
