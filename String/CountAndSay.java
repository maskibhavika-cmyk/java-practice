
public class CountAndSay {

    public static String countAndSay(int n) {

        String ans = "1";

        for (int i = 1; i < n; i++) {

            String temp = "";
            int count = 1;

            for (int j = 0; j < ans.length(); j++) {

                if (j + 1 < ans.length() && ans.charAt(j) == ans.charAt(j + 1)) {
                    count++;
                } 
                else {
                    temp = temp + count + ans.charAt(j);
                    count = 1;
                }
            }

            ans = temp;
        }

        return ans;
    }

    public static void main(String[] args) {

        int n = 4;

        System.out.println(countAndSay(n));
    }
}
