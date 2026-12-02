import java.util.ArrayList;

public class RatInAMaze {
    
    public ArrayList<String> findPath(int[][] maze) {

        ArrayList<String> ans = new ArrayList<>();
        int n = maze.length;

        if (maze[0][0] == 0) {
            return ans;
        }

        boolean[][] visited = new boolean[n][n];

        solve(maze, 0, 0, "", visited, ans);

        return ans;
    }

    void solve(int[][] maze, int row, int col,
               String path, boolean[][] visited,
               ArrayList<String> ans) {

        int n = maze.length;

        if (row == n - 1 && col == n - 1) {
            ans.add(path);
            return;
        }

        if (row < 0 || col < 0 || row >= n || col >= n ||
            maze[row][col] == 0 || visited[row][col]) {
            return;
        }

        visited[row][col] = true;

        solve(maze, row + 1, col, path + "D", visited, ans);
        solve(maze, row, col - 1, path + "L", visited, ans);
        solve(maze, row, col + 1, path + "R", visited, ans);
        solve(maze, row - 1, col, path + "U", visited, ans);

        visited[row][col] = false;
    }
}


