
public class MultiplyStrings {

    public static String multiply(String num1, String num2) {

        if (num1.equals("0") || num2.equals("0")) {
            return "0";
        }

        int n = num1.length();
        int m = num2.length();

        int[] ans = new int[n + m];

        for (int i = n - 1; i >= 0; i--) {
            for (int j = m - 1; j >= 0; j--) {

                int mul = (num1.charAt(i) - '0') *
                          (num2.charAt(j) - '0');

                int sum = mul + ans[i + j + 1];

                ans[i + j + 1] = sum % 10;
                ans[i + j] += sum / 10;
            }
        }

        String result = "";

        for (int num : ans) {
            if (!(result.isEmpty() && num == 0)) {
                result += num;
            }
        }

        return result;
    }

    public static void main(String[] args) {

        String num1 = "123";
        String num2 = "456";

        System.out.println(multiply(num1, num2));
    }
}
