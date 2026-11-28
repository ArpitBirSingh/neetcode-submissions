class Solution {
    public List<List<Integer>> subsetsWithDup(int[] arr) {
        List<List<Integer>> res = new ArrayList<>();
        Arrays.sort(arr);
        helper(arr, 0, new ArrayList<>(), res);
        return res;
    }

    private void helper(int[] arr, int i, List<Integer> curr, List<List<Integer>> res) {
        res.add(new ArrayList<>(curr));

        for (int j = i; j < arr.length; j++) {
            if (j > i && arr[j] == arr[j - 1])
                continue;
            curr.add(arr[j]);
            helper(arr, j + 1, curr, res);
            curr.remove(curr.size() - 1);
        }
    }
}