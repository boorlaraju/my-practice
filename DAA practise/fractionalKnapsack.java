public class fractionalKnapsack {

    // Method to calculate the maximum value we can get
    public static double ks(int val[], int wt[], int W, int n) {
        double res = 0;
        for (int i = 0; i < n; i++) {
            if (wt[i] <= W) {
                res += val[i];
                W -= wt[i];
            } else {
                res += ((double) W / wt[i]) * val[i];
                break;
            }
        }
        return res;
    }

    // Method to sort items based on value-to-weight ratio
    static void sort(int wt[], int val[]) {
        int n = val.length;
        double[] ratio = new double[n];
        
        for (int i = 0; i < n; i++) {
            ratio[i] = (double) val[i] / wt[i];
        }
        
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (ratio[j] < ratio[j + 1]) {
                    // swap value array
                    int tempVal = val[j];
                    val[j] = val[j + 1];
                    val[j + 1] = tempVal;

                    // swap weight array
                    int tempWt = wt[j];
                    wt[j] = wt[j + 1];
                    wt[j + 1] = tempWt;

                    // swap ratio array
                    double tempRatio = ratio[j];
                    ratio[j] = ratio[j + 1];
                    ratio[j + 1] = tempRatio;
                }
            }
        }
    }

    public static void main(String args[]) {
        int wt[] = {7, 4, 5, 2};
        int val[] = {28, 20, 24, 3};
        int W = 11;
        
        fractionalKnapsack.sort(wt, val);

        for (int i = 0; i < val.length; i++) {
            System.out.print(val[i] + " ");
        }
        System.out.println();
        for (int i = 0; i < wt.length; i++) {
            System.out.print(wt[i] + " ");
        }

        double res = fractionalKnapsack.ks(val, wt, W, 4);
        System.out.println();
        System.out.println("res=" + res);
    }
}
