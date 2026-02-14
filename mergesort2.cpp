#include<iostream>
using namespace std;
void merge(int arr[],int low ,int mid,int high)
{
    int left=low;
    int right=mid+1;
    int temp[high+1];
    int k=0;
    while(left<=mid && right<=high)
    {
        if(arr[left]<arr[right])
        {
            temp[k++]=arr[left++];
        }
        else
        {
            temp[k++]=arr[right++];
        }
    }
    if(left>mid)
    {
        while(right<=high)
        {
            temp[k++]=arr[right++];
        }
    }
    else{
        while(left<=mid)
        {
            temp[k++]=arr[left++];
        }
    }
    for(int i=low;i<=high;i++)
    {
        arr[i]=temp[i-low];
    }
}
void mergesort(int arr[],int low ,int high)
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
    cout<<"enter size of array ";
    cin>>n;
    int arr[n];
    cout<<"enter elements of array ";
    for(int i=0;i<n;i++)
    {
        cin>>arr[i];
    }
    mergesort(arr,0,n-1);
     for(int i=0;i<n;i++)
    {
        cout<<arr[i]<<" ";
    }
}