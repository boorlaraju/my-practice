public class Unbounded_0_1_knapsack {

    public static int max(int a,int b,int c)
    {
        if(a>b && a>c) return a;
        else if(b>c) return b;
        else return c;
    }

    static int wt[]={3,2,5,4};
    // static int wt[]={2,3,4,5,6,7,8};
    static int val[]={20,16,45,40};
    // static int val[]={2,3,4,5,6,7,8};

    public static int ks(int n,int w)
    {
        if(n==0 ||w==0)
        {
            return 0;
        }
        // return max(val[n-1]+ks(n, w-wt[n-1]),val[n-1]+ks(n-1,w-wt[n-1]),ks(n-1,w));
        int a=0,b=0,c=0;
        // if(w>=wt[n-1])
        if(wt[n-1]<=w)
        {
            a=val[n-1]+ks(n,w-wt[n-1]);  //1
            // b=val[n-1]+ks(n-1,w-wt[n-1]);//2
            c=ks(n-1,w);                 //3
            return Math.max(a,c);
        }
        else
        {
            c=ks(n-1,w);
            return c;
        }
        // return max(a,b,c);
  
    }
    public static void main(String[] args) 
    {
        // int w=8;
        int w=5;
        int n=wt.length;
        System.out.println(ks(n,w));
    }
}
