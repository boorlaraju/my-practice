import java.util.Arrays;
public class generate_bin_numbers {

    
    public static void generate(int arr[],int pos)
    {
        if(pos==arr.length)
        {
            System.out.println(Arrays.toString(arr));
            return;
        }
        for(int i=0;i<2;i++)
        {
            arr[pos]=i;
            generate(arr,pos+1);
        }
    }
    
    
    public static void main(String args[])
    {
        int n=3;
        int arr[]=new int[n];
        generate(arr,0);
    }
}
