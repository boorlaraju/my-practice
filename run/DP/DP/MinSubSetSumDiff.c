#include<stdio.h>
#include<stdbool.h>
#include<limits.h>

int arr[10];

int min(int a,int b)
{
    return a<b?a:b;
}

int mssd(int sum,int n)
{
    bool a[n+1][sum+1];
    for(int i=0;i<=n;i++)
    {
        for(int j=0;j<=sum;j++)
        {
            if(j==0)
            {
                a[i][j] = true;
            }
            else if(i==0)
            {
                a[i][j] = false;
            }
            else if(arr[i-1]<=sum)
            {
                a[i][j] = a[i-1][j-arr[i-1]] || a[i-1][j];
            }
            else 
            {
                a[i][j] = a[i-1][j];
            }
        }
    }
    int minm = INT_MAX;
    for(int i=0;i<=sum/2;i++)
    {
        if(a[n][i])
        {
            minm = min(minm,sum-2*i);
        }
    }
    return minm;
}

void main()
{
    int n,sum;
    printf("Enter array size : ");
    scanf("%d",&n);
    printf("Enter array elements : ");
    for(int i=0;i<n;i++)
    {
        scanf("%d",&arr[i]);
        sum+=arr[i];
    }
    int minDiff = mssd(sum,n);
    printf("Min subset difference is : %d\n",minDiff);
}