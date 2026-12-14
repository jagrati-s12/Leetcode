class Solution {
    public boolean isValidSudoku(char[][] board) {

        for (int row= 0;row< 3; row++) {
            for (int col= 0; col< 3; col++) {

                HashSet<Character> set = new HashSet<>();

                for (int i =row* 3; i <row* 3 + 3; i++) {
                    for (int j = col* 3; j < col* 3 + 3; j++) {

                        char ch = board[i][j];

                        if (ch == '.') continue;

                        if (set.contains(ch)) {
                            return false;
                        }

                        set.add(ch);
                    }
                }
            }
        }

        for (int i = 0; i < 9; i++) {
            HashSet<Character> set = new HashSet<>();
            for (int j = 0; j < 9; j++) {
                char ch = board[i][j];
                if (ch == '.') continue;
                if (set.contains(ch)) {
                    return false;
                }
                set.add(ch);
            }
        }

        for (int j = 0; j < 9; j++) {
            HashSet<Character> set = new HashSet<>();
            for (int i = 0; i < 9; i++) {
                char ch = board[i][j];
                if (ch == '.') continue;
                if (set.contains(ch)) {
                    return false;
                }
                set.add(ch);
            }
        }
        return true;
    }
}
