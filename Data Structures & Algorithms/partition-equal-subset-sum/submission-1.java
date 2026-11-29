class Solution {
    public boolean canPartition(int[] nums) {
        if (sum(nums) % 2 != 0) {
            return false;
        }
        int total = sum(nums) / 2;
        int n = nums.length;
        Set<Integer> dp = new HashSet<>();
        dp.add(0);
        for (int num : nums) {
            Set<Integer> newDP = new HashSet<>(dp);
            
            for (int i : dp) {
                if (num + i == total) {
                    return true;
                }
                if (num + i < total) {
                    newDP.add(num + i);
                }
            }
            dp = newDP;
        }
        return false;
    }
    private int sum(int[] nums) {
        int total = 0;
        for (int num : nums) {
            total += num;
        }
        return total;
    }
}
