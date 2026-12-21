
public class ZigzagConversion {
    public static void main(String[] args) {

        String s = "PAYPALISHIRING";
        int numRows = 3;

        if (numRows == 1 || numRows >= s.length()) {
            System.out.println(s);
            return;
        }

        StringBuilder[] rows = new StringBuilder[numRows];

        for (int i = 0; i < numRows; i++) {
            rows[i] = new StringBuilder();
        }

        int row = 0;
        int direction = 1;

        for (int i = 0; i < s.length(); i++) {

            rows[row].append(s.charAt(i));

            if (row == 0) {
                direction = 1;
            }

            if (row == numRows - 1) {
                direction = -1;
            }

            row = row + direction;
        }

        String ans = "";

        for (int i = 0; i < numRows; i++) {
            ans += rows[i].toString();
        }

        System.out.println(ans);
    }
}
