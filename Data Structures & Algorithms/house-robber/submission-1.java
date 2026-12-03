class Solution {
    public int rob(int[] nums) {
        int n=nums.length;
        Integer dp[]=new Integer[n+1];
        return Math.max(helper1(nums, n-1, dp), helper1(nums, n-2, dp));
    }

    private int helper1(int[] nums, int n, Integer[] dp) {
        if(n<0) 
            return 0;
        if(dp[n]!=null) 
            return dp[n];
        return dp[n]=Math.max(helper1(nums, n-2, dp), helper1(nums, n-3, dp))+nums[n];
    }
}