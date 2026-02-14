
public class binSearch {

    public static int bs(int arr[],int l,int r,int t)
    {
        while (l<=r) 
        {
            int mid=(l+r)/2;

            if(arr[mid]==t)
            {
                return mid;
            }
            else if(t<arr[mid])
            {
                r=mid-1;
            }
            else
            {
                l=mid+1;
            }
        }
        return -1;
    }

    public static int rbs(int arr[],int l,int r,int t)
    {
        if(l<=r)
        {
            int mid=(l+r)/2;
            if(t==arr[mid]) return mid;
            else if(t<arr[mid]) return rbs(arr,l,mid-1,t);
            else return rbs(arr,mid+1,r,t);
        }
        return -1;
    }

    public static void main(String[] args) {
        
        int arr[]={1,2,3,4,5,6,7,8,9};
        // int res=bs(arr,0,arr.length-1,16);
        int res=rbs(arr,0,arr.length-1,6);
        System.out.println(res);
    }
    
}