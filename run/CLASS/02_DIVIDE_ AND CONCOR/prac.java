public class prac {


    public static void swap(int arr[],int a,int b)
    {
        int t=arr[a];
        arr[a]=arr[b];
        arr[b]=t;
    }


    public static int part(int arr[],int lb,int ub)
    {
        int start=lb;
        int end=ub;
        int pivot=arr[start];
        while(start<end)
        {
            while(arr[start]<=pivot && start<end)
            {
                start++;
            }
            while(arr[end]>pivot)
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


    public static void qs(int arr[],int lb,int ub)
    {
        if(lb<ub)
        {
            int pi=part(arr,lb,ub);
            qs(arr,lb,pi-1);
            qs(arr,pi+1,ub);
        }
    }

    public static void m(int arr[],int lb,int mid,int ub)
    {
        int b[]=new int[50];int k=0;
        int l=lb;
        int r=mid+1;

        while(l<=mid && r<=ub)
        {
            if(arr[l]<arr[r])
            {
                b[k++]=arr[l++];
            }
            else
            {
                b[k++]=arr[r++];
            }
        }
        while(l<=mid)
        {
            b[k++]=arr[l++];
        }
        while(r<=ub)
        {
            b[k++]=arr[r++];
        }

        for(int x=lb;x<=ub;x++)
        {
            arr[x]=b[x];
        }
    }

    public static void ms(int arr[],int lb,int ub)
    {
        if(lb<ub)
        {
            int mid=(lb+ub)/2;
            ms(arr,lb,mid);
            ms(arr,mid+1,ub);
            m(arr,lb,mid,ub);
        }
    }
    
    public static void main(String args[])
    {
        int arr[]={5,3,1,4,1,0};
        ms(arr,0,arr.length-1);
        for(int x: arr)
        {
            System.out.print(x+" ");
        }
    }
}
