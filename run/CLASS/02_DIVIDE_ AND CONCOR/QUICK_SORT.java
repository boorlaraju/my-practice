public class QUICK_SORT {

    public static void swap(int arr[],int a,int b)
    {
        int t=arr[a];
        arr[a]=arr[b];
        arr[b]=t;
    }

    public static int part_ASC(int arr[],int lb,int ub)
    {
        int start=lb;
        int end=ub;
        int pivot=arr[lb];
        while (start<end) 
        {
            while (arr[start]<=pivot && start<end) 
            {
                start++;
            }
            while (arr[end]>pivot) 
            {
                end--;
            }
            if(start<end)
            {
                swap(arr, start, end);
            }
        }
        swap(arr, lb, end);
        return end;
    }



    public static void quicksortASC(int arr[],int lb,int ub)
    {
        if(lb<ub)
        {
            int pi=part_ASC(arr,lb,ub);
            quicksortASC(arr, lb,pi-1);
            quicksortASC(arr, pi+1, ub);
        }
    }

    public static void main(String[] args) {
        // int arr[]={3,2,1,1};
        int arr[]={3,2,1,1,3,4};
        quicksortASC(arr,0,arr.length-1);
        // quicksortDSC(arr,0,arr.length-1);

        for(int x: arr)
        {
            System.out.print(x+" ");;
        }
    }


    // Quick Sort for Decending Order

    public static void quicksortDSC(int arr[],int lb,int ub)
    {
        if(lb<ub)
        {
            int loc=part_DSC(arr,lb,ub);
            quicksortDSC(arr,lb,loc-1);
            quicksortDSC(arr,loc+1,ub);
        }
    }

    public static int part_DSC(int arr[],int lb,int ub)
    {
        int start=lb;
        int end=ub;
        int pivot=arr[start];
        while(start<end)
        {
            while(arr[start]>=pivot && start<end)
            {
                start++;
            }
            while(arr[end]<pivot)
            {
                end--;
            }
            if(start<end)
            {
                swap(arr,start,end);
            }
        }
        swap(arr,lb,end);
        return end;
    }    
}
