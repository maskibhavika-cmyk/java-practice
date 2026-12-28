
import java.util.HashSet;

public class ValidSudoku {

    public static boolean isValidSudoku(char[][] board) {

        // Check rows
        for (int i = 0; i < 9; i++) {

            HashSet<Character> set = new HashSet<>();

            for (int j = 0; j < 9; j++) {

                char ch = board[i][j];

                if (ch != '.') {
                    if (set.contains(ch)) {
                        return false;
                    }
                    set.add(ch);
                }
            }
        }

        // Check columns
        for (int j = 0; j < 9; j++) {

            HashSet<Character> set = new HashSet<>();

            for (int i = 0; i < 9; i++) {

                char ch = board[i][j];

                if (ch != '.') {
                    if (set.contains(ch)) {
                        return false;
                    }
                    set.add(ch);
                }
            }
        }

        // Check 3x3 boxes
        for (int r = 0; r < 9; r += 3) {
            for (int c = 0; c < 9; c += 3) {

                HashSet<Character> set = new HashSet<>();

                for (int i = r; i < r + 3; i++) {
                    for (int j = c; j < c + 3; j++) {

                        char ch = board[i][j];

                        if (ch != '.') {
                            if (set.contains(ch)) {
                                return false;
                            }
                            set.add(ch);
                        }
                    }
                }
            }
        }

        return true;
    }

    public static void main(String[] args) {

        char[][] board = {
            {'5','3','.','.','7','.','.','.','.'},
            {'6','.','.','1','9','5','.','.','.'},
            {'.','9','8','.','.','.','.','6','.'},
            {'8','.','.','.','6','.','.','.','3'},
            {'4','.','.','8','.','3','.','.','1'},
            {'7','.','.','.','2','.','.','.','6'},
            {'.','6','.','.','.','.','2','8','.'},
            {'.','.','.','4','1','9','.','.','5'},
            {'.','.','.','.','8','.','.','7','9'}
        };

        System.out.println(isValidSudoku(board));
    }
}
