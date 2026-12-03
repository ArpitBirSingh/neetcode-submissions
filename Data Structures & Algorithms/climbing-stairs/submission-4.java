class Solution {
    public int climbStairs(int n) {
        Integer[] dp=new Integer[n+1];
        return helper2(dp, n);
    }
    
//	    private int helper1(Integer[] dp, int n) {
//	        if(n==0) return 1;
//	        else if(n<0) return 0;
//	        
//	    	if(dp[n]!=null) 
//	    		return dp[n];
//	        
//	        return dp[n]=helper1(dp, n-1)+helper1(dp, n-2);
//	    }
    
    private int helper2(Integer[] dp, int n) {
        dp[0]=1; dp[1]=1;
        for(int i=2; i<dp.length; i++) {
            dp[i]=dp[i-1]+dp[i-2];
        }
        return dp[n];
    }
}