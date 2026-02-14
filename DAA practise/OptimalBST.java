public class OptimalBST {

    int freq[];
    int val[];
    OptimalBST(int freq[] ,int val[])
    {
        this.freq=freq;
        this.val=val;
    }

    int  OBST(int i,int j)
    {
        
        if(i>j)
        {
            return 0;
        }
        if(i==j)
        {
            return freq[i];
        }
        int min=Integer.MAX_VALUE;
        for(int k=i;k<=j;k++)
        {
            int val= OBST(i,k-1) + OBST(k+1,j) + sum( freq,i,j);
            if(val<min)
            {
                min=val;
            }
        }
        return min;
    }
    int sum(int freq[],int i,int j)
    {
        int sum=0;
        for(int k=i;k<=j;k++)
        {
            sum=sum+freq[k];
        }
        return sum;
    }

    public static void main(String[] args) {
        
        int n=3;
        int val[]={2,3,4,5};
        int freq[]={8,4,6,3};
         
        OptimalBST b = new OptimalBST(freq, val);
        int res=b.OBST(0, freq.length-1);
        System.out.println(res);

    }
}
