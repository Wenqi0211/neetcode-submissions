class Solution {
    public boolean canPartition(int[] nums) {
        if (sum(nums) % 2 != 0) {
            return false;
        }
        int total = sum(nums) / 2;
        boolean[] dp = new boolean[total + 1];
        int n = nums.length;
        dp[0] = true;
        for (int i = 0; i < n; i++) {
            for (int j = total; j >= nums[i]; j-- ) {
                dp[j] = dp[j] || dp[j - nums[i]];
            }
        }
        return dp[total];
    }
    private int sum(int[] nums) {
        int total = 0;
        for (int num : nums) {
            total += num;
        }
        return total;
    }
}
