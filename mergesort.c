#include<stdio.h>
void merge(int arr[],int low,int mid,int high)
{
    int left=low;
    int right=mid+1;
    int b[high+1];
    int k=0;
    while(left<=mid && right<=high)
    {
        if(arr[left]<arr[right])
        {
            b[k++]=arr[left++];

        }
        else{
            b[k++]=arr[right++];
        }
    }
    if(right>high)
    {
        while(left<=mid)
        {
            b[k++]=arr[left++];
        }
    }
    else
    {
        while(right<=high)
        {
            b[k++]=arr[right++];
        }
    }
    for(int i=low;i<high+1;i++)
    {
        arr[i]=b[i-low];
    }
}

void mergesort(int arr[],int low,int high)
{
    int mid;
    if(low<high)
    {
        mid=(low+high)/2;
        mergesort(arr,low,mid);
        mergesort(arr,mid+1,high);
        merge(arr,low,mid,high);
    }
}
int main()
{
    int n;
    printf("enter number of elements");
    scanf("%d",&n);
    int arr[n];
    for(int i=0;i<n;i++)
    {
        scanf("%d",&arr[i]);
    }
    mergesort(arr,0,n-1);
    for(int i=0;i<n;i++)
    {
        printf("%d",arr[i]);
    }
}