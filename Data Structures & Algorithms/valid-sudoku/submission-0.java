class Solution {
    public boolean isValidSudoku(char[][] board) {
        int n = board.length;
        int m = board[0].length;

        // row-wise check
        for(int i=0; i<n; i++)
        {
            Set<Character> set = new HashSet<>();
            for(int j=0;j<m;j++)
            {
                if (board[i][j] == '.') continue;
                if(set.contains(board[i][j]))
                   break;
                set.add(board[i][j]);
            }
        }

        //column-wise check
         for(int i=0; i<n; i++)
        {
            Set<Character> set = new HashSet<>();
            for(int j=0;j<m;j++)
            {
                if (board[j][i] == '.') continue;
                if(set.contains(board[j][i]))
                   break;
                set.add(board[j][i]);
            }
        }

         for (int square = 0; square < 9; square++) {
            Set<Character> seen = new HashSet<>();
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    int row = (square / 3) * 3 + i;
                    int col = (square % 3) * 3 + j;
                    if (board[row][col] == '.') continue;
                    if (seen.contains(board[row][col])) return false;
                    seen.add(board[row][col]);
                }
            }
        }

   

        return true;
    }
}
