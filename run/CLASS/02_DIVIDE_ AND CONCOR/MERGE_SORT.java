public class MERGE_SORT
{
    static int temp[]=new int[50]; //use of temp array

    //For ASCENDING ORDER

    public static void merge_ASC(int arr[],int lb,int mid,int ub)
    {
        int left=lb;
        int right=mid+1;
        int k=lb;
        while (left<=mid && right<=ub) 
        {
            if(arr[left]<arr[right])
            {
                temp[k]=arr[left];
                left++;
                k++;
            }
            else
            {
                temp[k]=arr[right];
                k++;
                right++;
            }
        }
        while (left<=mid) 
        {
            temp[k]=arr[left];
            left++;
            k++;
        }
        while (right<=ub) 
        {
            temp[k]=arr[right];
            right++;
            k++;
        }
        for(int i=lb;i<=ub;i++)
        {
            arr[i]=temp[i];
        }
    }

    public static void mergeSortASC(int arr[],int lb,int ub)
    {
        if(lb<ub)
        {
            int mid=(lb+ub)/2;
            mergeSortASC(arr, lb, mid);
            mergeSortASC(arr, mid+1, ub);
            merge_ASC(arr, lb, mid, ub);
        }
    }
    public static void main(String[] args) 
    {
        int arr[]={2,1,3,5,1};
        // mergeSortASC(arr,0,arr.length-1);
        mergeSortDSC(arr,0,arr.length-1);
        for(int x: arr)
        {
            System.out.print(x+" ");
        }
    }

    //FOR DECENDING ORDER

    public static void mergeSortDSC(int arr[],int lb,int ub)
    {
        if(lb<ub)
        {
            int mid=(lb+ub)/2;
            mergeSortDSC(arr,lb,mid);
            mergeSortDSC(arr,mid+1,ub);
            merge_DSC(arr,lb,mid,ub);
        }
    }

    public static void merge_DSC(int arr[],int lb,int mid,int ub)
    {
        int left=lb;
        int right=mid+1;
        int k=0; //to operate the tempa array

        while(left<=mid && right<=ub )
        {
            if(arr[left]>arr[right])
            {
                temp[k]=arr[left];
                left++;
                k++;
            }
            else  //arr[right]>arr[left]
            {
                temp[k]=arr[right];
                right++;
                k++;
            }
        }
        while (left<=mid) 
        {
            temp[k]=arr[left];
            left++;
            k++;
        }
        while (right<=ub) 
        {
            temp[k]=arr[right];
            right++;
            k++;
        }

        for(int i=lb;i<=ub;i++)
        {
            arr[i]=temp[i];
        }
    }
}