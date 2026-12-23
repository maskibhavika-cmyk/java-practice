
public class StringToInteger {
    public static void main(String[] args) {

        String s = "   -123";
        int i = 0;
        int sign = 1;
        long ans = 0;

        while (i < s.length() && s.charAt(i) == ' ') {
            i++;
        }

        if (i < s.length() && (s.charAt(i) == '+' || s.charAt(i) == '-')) {
            if (s.charAt(i) == '-') {
                sign = -1;
            }
            i++;
        }

        while (i < s.length() && Character.isDigit(s.charAt(i))) {

            int digit = s.charAt(i) - '0';
            ans = ans * 10 + digit;

            if (ans * sign > Integer.MAX_VALUE) {
                ans = Integer.MAX_VALUE;
                sign = 1;
                break;
            }

            if (ans * sign < Integer.MIN_VALUE) {
                ans = Integer.MIN_VALUE;
                sign = 1;
                break;
            }

            i++;
        }

        System.out.println((int)(ans * sign));
    }
}
