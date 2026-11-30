class Solution {

    public List<List<Integer>> combinationSum2(int[] arr, int target) {
        List<List<Integer>> res=new ArrayList<>();
        Arrays.sort(arr);
        helper(arr, 0, target, new ArrayList<>(), res);
        return res;
    }

    private void helper(int[] arr, int i, int target, List<Integer> curr, 
        List<List<Integer>> res) {
        
        if(target<0) 
            return;
        else if(target==0)
            res.add(new ArrayList<>(curr));
        
        for(int j=i; j<arr.length; j++) {
            if(j!=i && arr[j]==arr[j-1]) continue;
            curr.add(arr[j]);
            helper(arr, j+1, target-arr[j], curr, res);
            curr.remove(curr.size()-1);
        }
    }

}