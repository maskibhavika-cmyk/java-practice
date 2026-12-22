
public class DivideTwoInteger {
    public static void main(String[] args) {

        int dividend = 10;
        int divisor = 3;

        long a = Math.abs((long) dividend);
        long b = Math.abs((long) divisor);

        long ans = 0;

        while (a >= b) {
            a = a - b;
            ans++;
        }

        if ((dividend < 0) != (divisor < 0)) {
            ans = -ans;
        }

        if (dividend == Integer.MIN_VALUE && divisor == -1) {
            ans = Integer.MAX_VALUE;
        }

        System.out.println("Answer: " + ans);
    }
}
