#include<iostream>
using namespace std;
int partision(int arr[],int low ,int high)
{
    int pivot=low;
    int i=low;
    int j=high;
    while(i<j)
    {
        while(arr[i]<=arr[pivot]  &&  i<=high)
        {
            i++;
        }
        while(arr[j]>arr[pivot]  &&  j>=low)
        {
            j--;
        }
        if(i<j)
        {
            int temp;
            temp=arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
        }
    }
    int temp=arr[low];
    arr[low]=arr[j];
    arr[j]=temp;
    return j;

    
}
void quicksort(int arr[],int low,int high)
{
    if(low<high)
    {
        int partion_index=partision(arr,low,high);
        quicksort(arr,low,partion_index-1);
        quicksort(arr,partion_index+1,high);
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
    quicksort(arr,0,n-1);
     for(int i=0;i<n;i++)
    {
        cout<<arr[i]<<" ";
    }
}