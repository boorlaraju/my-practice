import java.util.Arrays;

public class MCM {

    public static int mcm(int arr[],int i,int j){
        if(i == j) return 0;
        int min=Integer.MAX_VALUE;
        for(int k=i;k<j;k++){
            int val=mcm(arr,i,k)+mcm(arr,k+1,j)+arr[i-1]*arr[k]*arr[j]; //placing brackets
            min=Math.min(val,min);
        }
        return min;
    }
    public static int MEM_mcm(int arr[],int i, int j,int dp[][]){
        if(dp[i][j]!=-1) return dp[i][j];
        if(i==j) 
        return dp[i][j]=0;
        int min=Integer.MAX_VALUE;
        for(int k=i;k<j;k++){
            int val=MEM_mcm(arr, i, k,dp)+MEM_mcm(arr, k+1, j, dp)+arr[i-1]*arr[k]*arr[j];
            min=Math.min(val,min);
        }
        return dp[i][j]=min;
    }
    public static int tab(int arr[],int i,int j,int dp[][]){
       for(int l=0;l<arr.length;l++)
       {
            for(i=1;i<arr.length-l;i++)
            {
                j=i+l;
                if(i == j) dp[i][j]=0;
                else{
                    int min=Integer.MAX_VALUE;
                    for(int k=i;k<j;k++){
                        int val=dp[i][k]+dp[k+1][j]+arr[i-1]*arr[k]*arr[j];
                        min=Math.min(val,min);
                    }
                    dp[i][j]=min;
                }
            }
        }

    for(int x[]:dp){ 
            System.out.println(Arrays.toString(x));
        }
        return dp[i][j];
    }
    public static void main(String[] args) {
        //take input n matrices and
        //create a input size 
        int arr[]={3,4,2,3,2};
        int i=1;  //where to put the bracket
        int j=arr.length-1; //number of matries
        // System.out.println(mcm(arr,i,j));
        int dp[][]=new int[arr.length][arr.length];
        for(int x[]:dp){ Arrays.fill(x,-1); }

        // System.out.println(MEM_mcm(arr,i,j,dp));
        System.out.println(tab(arr,i,j,dp));
    }
    
}