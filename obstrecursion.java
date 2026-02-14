import java.util.*;
public class OBST1 {
    static int addition(int []fre,int i,int j){
        int sum=0;
        while(i<=j){
             sum+=fre[i];
             i++;
        }
        return sum;
    }
    static int obst(int i,int j,int[] fre){
        if(i>j){
            return 0;
        }
        if(i==j){
            return fre[i];
        }
        int min=Integer.MAX_VALUE;
        for(int k=i;k<=j;k++){
            int val= obst(i,k-1,fre)+obst(k+1,j,fre)+addition(fre,i,j);
            if(val<min){
                min=val;
            }
        }
        return min;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int fre[]=new int[n+1];
        for(int i=1;i<=n;i++){
            fre[i]=sc.nextInt();
        }
        int res=obst(1,n,fre);
        System.out.println(res);
        sc.close();
    }
}
