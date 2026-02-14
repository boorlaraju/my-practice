public class OptimalBST_tab {

    int[] freq;

    int[] val;
    int[][] dp;
    int[][] sumFreq;

    OptimalBST_tab(int[] freq, int[] val) {
        this.freq = freq;
        this.val = val;
        int n = freq.length;
        
        // Initialize DP and sum frequency tables
        dp = new int[n][n];
        sumFreq = new int[n][n];

        // Compute cumulative frequency sums
        for (int i = 0; i < n; i++) {
            sumFreq[i][i] = freq[i];
            for (int j = i + 1; j < n; j++) {
                sumFreq[i][j] = sumFreq[i][j - 1] + freq[j];
            }
        }

        // Fill the DP table
        for (int length = 1; length <= n; length++) {  // length of the subarray
            for (int i = 0; i <= n - length; i++) {  // start index of the subarray
                int j = i + length - 1;  // end index of the subarray
                if (i == j) {
                    dp[i][j] = freq[i];
                }else if(i>j)
                {
                    dp[i][j]=0;
                } 
                else {
                    dp[i][j] = Integer.MAX_VALUE;
                    for (int k = i; k <= j; k++) {
                        int cost = dp[i][k - 1]+
                                   dp[k + 1][j]+
                                   sumFreq[i][j];
                        if (cost < dp[i][j]) {
                            dp[i][j] = cost;
                        }
                    }
                }
            }
        }
    }

    int getOptimalCost() {
        return dp[0][freq.length - 1];
    }

    public static void main(String[] args) {
        int freq[] = {8, 4, 6, 3};
        int val[] = {2, 3, 4, 5};

        OptimalBST_tab b = new OptimalBST_tab(freq, val);
        int res = b.getOptimalCost();
        System.out.println("Optimal cost of BST: " + res);
    }
}
 