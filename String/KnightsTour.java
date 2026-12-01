
    
import java.util.Scanner;

public class KnightsTour {

    static int m, n;

    // Knight ki 8 movements
    static int dx[] = {2, 1, -1, -2, -2, -1, 1, 2};
    static int dy[] = {1, 2, 2, 1, -1, -2, -2, -1};

    static boolean solve(int board[][], int r, int c, int step) {

        // Saare cells visit ho gaye
        if (step == m * n) {
            return true;
        }

        // 8 possible moves check karo
        for (int i = 0; i < 8; i++) {

            int nr = r + dx[i];
            int nc = c + dy[i];

            // Check karo move valid hai ya nahi
            if (nr >= 0 && nr < m &&
                nc >= 0 && nc < n &&
                board[nr][nc] == -1) {

                // Cell visit karo
                board[nr][nc] = step;

                // Recursion call
                if (solve(board, nr, nc, step + 1)) {
                    return true;
                }

                // Backtracking
                board[nr][nc] = -1;
            }
        }

        return false;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter rows and columns:");
        m = sc.nextInt();
        n = sc.nextInt();

        System.out.println("Enter starting row and column:");
        int r = sc.nextInt();
        int c = sc.nextInt();

        int board[][] = new int[m][n];

        // Sabhi cells ko -1 se fill karo
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                board[i][j] = -1;
            }
        }

        // Starting position
        board[r][c] = 0;

        solve(board, r, c, 1);

        // Answer print karo
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}


