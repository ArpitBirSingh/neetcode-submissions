	class Solution {
	    public int minCostClimbingStairs(int[] cost) {
	    	int n=cost.length;
	    	Integer[] dp=new Integer[n+1];
	    	return helper1(cost, dp, n);
	    }
	    
	    private int helper1(int[] cost, Integer[] dp, int n) {
	        
	    	if(n==0||n==1) 
	        	return cost[n];
	        
	    	if(dp[n]!=null) 
	    		return dp[n];
	    	
	    	int c=0;
	    	if(n<cost.length) 
	    		c=cost[n];
	    	
	        return dp[n]=Math.min(helper1(cost, dp, n-1), helper1(cost, dp, n-2))+c;
	    }
    
//	    private int helper2(Integer[] dp, int n) {
//	    	dp[0]=1; dp[1]=1;
//	    	for(int i=2; i<dp.length; i++) {
//	    		dp[i]=dp[i-1]+dp[i-2];
//	    	}
//	    	return dp[n];
//	    }
	}