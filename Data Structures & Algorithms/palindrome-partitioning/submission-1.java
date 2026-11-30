class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> res = new ArrayList<>();
        helper(s, 0, new ArrayList<>(), res);
        return res;
    }

    private void helper(String s, int i, List<String> curr, List<List<String>> res) {
        
        if(i==s.length()) 
            res.add(new ArrayList<>(curr));

        for(int j=i; j<s.length(); j++) {
            // String prefix=s.substring(j, s.length());
            String prefix=s.substring(i, j+1);
            if(isPalindrome(prefix)) {
                // System.out.println(prefix);
                curr.add(prefix);
                helper(s, j+1, curr, res);
                curr.remove(curr.size()-1);
            }
        }
    }

    private boolean isPalindrome(String s) {
        int l = 0, r = s.length() - 1;
        while (l < r) {
            if (s.charAt(l) != s.charAt(r))
                return false;
            l++;
            r--;
        }
        return true;
    }
}