public class MinimumSubsetDifference {

    public static int findMinSubsetDifference(int[] nums) {
        int n = nums.length;
        int sum = 0;
        for (int num : nums) {
            sum += num;
        }
        
        // dp[i][s] will be true if there is a subset of elements
        // from nums[0...i-1] with sum equal to s
        boolean[][] dp = new boolean[n + 1][sum + 1];
        
        // Initialize base case: an empty subset can have sum 0
        dp[0][0] = true;
        
        // Fill dp table
        for (int i = 1; i <= n; i++) {
            for (int s = 0; s <= sum; s++) {
                dp[i][s] = dp[i - 1][s];
                if (nums[i - 1] <= s) {
                    dp[i][s] = dp[i][s] || dp[i - 1][s - nums[i - 1]];
                }
            }
        }
        
        // Find the minimum difference
        int minDiff = Integer.MAX_VALUE;
        for (int s = 0; s <= sum / 2; s++) {
            if (dp[n][s]) {
                minDiff = Math.min(minDiff, sum - 2 * s);
            }
        }
        
        return minDiff;
    }

    public static void main(String[] args) {
        int[] nums = {1, 6, 11, 5};
        int minSubsetDifference = findMinSubsetDifference(nums);
        System.out.println("Minimum subset difference: " + minSubsetDifference);
    }
}

