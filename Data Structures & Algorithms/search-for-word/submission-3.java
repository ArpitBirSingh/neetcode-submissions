class Solution {

    int[] directions = new int[] { -1, 0, 1, 0, -1 };

    public boolean exist(char[][] board, String word) {
        boolean visited[][] = new boolean[board.length][board[0].length];

        for (int r = 0; r < board.length; r++) {
            for (int c = 0; c < board[0].length; c++) {
                if (helper(board, visited, r, c, word, 0)) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean helper(char[][] board, boolean[][] visited, int i, int j, String word, int k) {

        if (k == word.length())
            return true;

        if (i < 0 || j < 0 || i >= board.length || j >= board[0].length || visited[i][j] ||
                board[i][j] != word.charAt(k))
            return false;

        boolean ans = false;

        visited[i][j] = true;
        for (int d = 0; d < directions.length - 1; d++) {
            int newI = i + directions[d], newJ = j + directions[d + 1];
            if(helper(board, visited, newI, newJ, word, k + 1))
                return true;
            
        }
        visited[i][j] = false;
        
        return ans;
    }
}