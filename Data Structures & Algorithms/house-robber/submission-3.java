class Solution {
    public int rob(int[] nums) {
        int n=nums.length;
        Integer dp[]=new Integer[n+1];
        // return Math.max(helper1(nums, n-1, dp), helper1(nums, n-2, dp));
        return helper2(nums, n, dp);
    }

    // private int helper1(int[] nums, int n, Integer[] dp) {
    //     if(n<0) 
    //         return 0;
    //     if(dp[n]!=null) 
    //         return dp[n];
    //     return dp[n]=Math.max(helper1(nums, n-2, dp), helper1(nums, n-3, dp))+nums[n];
    // }

    private int helper2(int[] nums, int n, Integer[] dp) {
        for(int i=0; i<n; i++) {
            int a1=(i-2)<0 ? 0 : dp[i-2];
            int a2=(i-3)<0 ? 0 : dp[i-3];
            dp[i]=Math.max(a1, a2)+nums[i];
        }
        if(n==1) return dp[n-1];
        return Math.max(dp[n-1], dp[n-2]);
    }
}