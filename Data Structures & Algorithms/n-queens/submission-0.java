class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> res=new ArrayList<>();
        char[][] curr=new char[n][n];
        for(int i=0; i<n; i++) {
            for(int j=0; j<n; j++) {
                curr[i][j]='.';
            }
        }
        helper(curr, 0, res);
        return res;
    }
    
    private void helper(char[][] curr, int i, List<List<String>> res) {
        
        if(i==curr.length) {
            List<String> ans=new ArrayList<>();
            for(int r=0; r<curr.length; r++) {
                StringBuilder sb=new StringBuilder("");
                for(int c=0; c<curr.length; c++) {
                    sb.append(curr[r][c]);
                }
                ans.add(sb.toString());
            }
            res.add(ans);
        }
        
        for(int j=0; j<curr.length; j++) {            // try to place Queen in each column
            if(isSafe(curr, i, j)) {
                curr[i][j]='Q';
                helper(curr, i+1, res);     // try in row+1
                curr[i][j]='.';
            }
        }
    }

    private boolean isSafe(char[][] curr, int r, int c) {
        for(int i=r-1; i>=0; i--) {     // upwards
            if(curr[i][c]=='Q') return false;
        }

        for(int i=r-1, j=c-1; i>=0 && j>=0; i--,j--) {    // left diagonal
            if(curr[i][j]=='Q') return false;
        }

        for(int i=r-1, j=c+1; i>=0 && j<curr.length; j++,i--) {    // right diagonal
            if(curr[i][j]=='Q') return false;
        }

        return true;
    }
}