	class Solution {
	    public int minCostClimbingStairs(int[] cost) {
	    	int n=cost.length;
	    	Integer[] dp=new Integer[n+1];
	    	return helper2(cost, dp, n);
	    }
	    
//	    private int helper1(int[] cost, Integer[] dp, int n) {
//	        
//	    	if(n==0||n==1) 
//	        	return cost[n];
//	        
//	    	if(dp[n]!=null) 
//	    		return dp[n];
//	    	
//	    	int c= n<cost.length ? cost[n] : 0;
//	        return dp[n]=Math.min(helper1(cost, dp, n-1), helper1(cost, dp, n-2))+c;
//	    }
    
	    private int helper2(int[] cost, Integer[] dp, int n) {
	    	dp[0]=cost[0]; dp[1]=cost[1];
	    	
	    	for(int i=2; i<dp.length; i++) {
		    	int c= i<cost.length ? cost[i] : 0;
	    		dp[i]=Math.min(dp[i-1], dp[i-2])+c;
	    	}
	    	
	    	return dp[n];
	    }
	}