class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> res=new ArrayList<>();
        helper(nums, 0, new ArrayList<>(), res);
        return res;
    }

    private void helper(int[] nums, int i, List<Integer> curr, List<List<Integer>> res) {
        
        res.add(new ArrayList<>(curr));

        for(int j=i; j<nums.length; j++) {
            curr.add(nums[j]);
            helper(nums, j+1, curr, res);
            curr.remove(curr.size()-1);
        }
    }
}